Functional Requirements

User can:
- Search movies
- View theatres
- View shows
- View available seats
- Select seats
- Book seats
- Make payment
- Receive booking confirmation

Admin can:

- Add movies
- Add theatres
- Add screens
- Configure seats
- Create shows


"I'll focus primarily on the movie ticket booking flow rather than food ordering, hotel booking, or other BookMyShow features."


Core entities
Draw something like:

User
|
| makes
v
Booking
|
| for
v
Show
|
| belongs to
v
Screen
|
| belongs to
v
Theatre

Show ---- Movie
Screen ---- Seat

Theatre
    └── Screen
        └── Seat

Movie
    └── Show
        └── Screen

Seat locking
This is one of the things I'd absolutely expect you to discuss.

User selects seats
↓
Check availability
↓
Lock seats
↓
Payment
↓
Success → BOOKED
Failure/timeout → AVAILABLE


But verbally explain:
"In a real production system, I'd use an atomic database operation or distributed locking mechanism such as Redis to prevent two users from booking the same seat."

And importantly:
"The lock should have a TTL so abandoned bookings don't permanently block seats."

Payment — use Strategy Pattern
"I'm using Strategy because payment methods can grow independently. Adding a new payment method doesn't require modifying the existing payment logic."

But I'd say:
"Factory is useful if creation of payment implementations becomes more complex. For a very small implementation, I wouldn't introduce it unnecessarily."
That shows maturity.

"I'd have separate tables for Movie, Theatre, Screen, Seat, Show, ShowSeat, Booking and BookingSeat. ShowSeat is important because seat availability is specific to a particular show."
Movie
------
id
name
language
duration


Theatre
-------
id
name
location


Screen
------
id
theatre_id
name


Seat
----
id
screen_id
seat_number
seat_type


Show
----
id
movie_id
screen_id
start_time
end_time


ShowSeat
--------
show_id
seat_id
status
price


Booking
-------
id
user_id
show_id
status
total_amount


BookingSeat
-----------
booking_id
show_id
seat_id

"I'd put a uniqueness constraint on show_id + seat_id and use transactional/atomic updates when changing seat status to avoid double booking."



APIs — verbally

You can mention:
GET /movies
GET /movies/{id}

GET /theatres?location=Bangalore

GET /shows?movieId=123

GET /shows/{showId}/seats

POST /bookings

POST /payments



17. The most important interview discussion

After coding, expect the interviewer to attack your design with:

"What if two users select the same seat?"
Answer:
"We don't simply check availability and then update it because that creates a race condition. The check-and-lock needs to be atomic. I'd use a DB transaction with conditional update or a distributed locking mechanism. The lock also has an expiration time."

"What if payment fails?"
"Release the seat lock and mark the booking as failed/cancelled."

"What if payment succeeds but booking update fails?"
This is a more advanced question.
You can say:
"I'd use an idempotent payment operation and a reliable state transition/outbox-style mechanism. The booking state machine should allow us to recover from intermediate states instead of assuming payment and booking always complete atomically."
That's SDE-2 level thinking.


For BookMyShow, I'd recommend relational DB (MySQL/PostgreSQL) for the core booking data because we need strong consistency and transactions.


Why?
Booking requires consistency.
We must prevent double booking.
Transactions are useful for booking state changes.
show_id + seat_id can have a uniqueness constraint.
Relational modeling fits the relationships naturally.

"I'll use PostgreSQL as the primary database because booking requires strong consistency and transactional guarantees. For temporary seat locks, I can use Redis with TTL, while the database remains the source of truth."


"For the interview's in-memory implementation, I can use ScheduledExecutorService. In production, I'd prefer Redis with TTL because the application is distributed across multiple instances."


I'd say:

"For the interview's in-memory implementation, I can use ScheduledExecutorService. In production, I'd prefer Redis with TTL because the application is distributed across multiple instances."

For example:

Redis:

show:101:seat:A1
↓
user123
↓
TTL = 300s

After 300 seconds, Redis automatically removes the key.

That's actually better than maintaining a scheduler on every application server.



"I'll use a 5-minute TTL. In-memory, I can use ScheduledExecutorService; in production, I'd use Redis TTL. The lock also carries an expiry timestamp, so expired locks are treated as available immediately even if cleanup hasn't run yet."

"How would this work in production?", say:
"For the in-memory LLD implementation, I'll use ScheduledExecutorService for automatic expiry. In a distributed production system, I'd use Redis with a TTL so the lock expires automatically even when there are multiple application instances."


If the interviewer asks:

"Is your implementation thread safe?"

Say:

"Yes, for a single JVM, I've synchronized the check-and-lock operation so checking availability and acquiring the lock happens atomically. However, this doesn't work across multiple application instances because the locks are stored in local memory. In production, I'd move the locking mechanism to a shared store such as Redis with an atomic SET-NX operation and TTL, with the database as the source of truth."