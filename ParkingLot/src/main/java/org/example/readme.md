1. Clarify requirements

"Sure. Before I start designing, I'd like to clarify a few requirements."

Ask:

Do we have multiple floors?
What types of vehicles do we support?
Do we have different parking spot types?
Do we need ticket generation?
Do we need fee calculation and payment?
Do we need multiple entry and exit gates?

Then summarize:

"I'll assume we have multiple floors, bike/car/truck vehicles, different spot types, ticket generation, pricing, payment, and multiple entry/exit gates."

2. Identify the main entities

Then say:

"Based on these requirements, I see the following core entities."

Vehicle
ParkingSpot
ParkingFloor
ParkingLot
Ticket
EntryGate
ExitGate

Then briefly explain:

"Vehicle represents the vehicle entering the lot. ParkingSpot represents an individual spot. ParkingFloor contains multiple spots, and ParkingLot contains multiple floors. Ticket represents a parking session."

3. Explain relationships

Say:

"The main relationship is composition. A parking lot has multiple floors, and each floor has multiple parking spots."

ParkingLot
|
| has many
↓
ParkingFloor
|
| has many
↓
ParkingSpot

Then:

"A parking spot can contain zero or one vehicle, while a ticket is associated with the vehicle and its allocated parking spot."

4. Identify changing behavior

This is where you show LLD maturity.

Say:

"Next, I'd identify the parts of the system that are likely to change."

For example:

Parking allocation
Pricing
Payment

Then:

"Parking allocation could change—for example, we might want nearest-spot allocation or EV-first allocation. Pricing could change based on weekends or vehicle type. Payment could support UPI, card, or cash."

Therefore:

ParkingStrategy
PricingStrategy
PaymentStrategy
5. Explain Strategy Pattern

Say:

"I'll use the Strategy Pattern for these behaviors. ParkingLot will depend on the interfaces rather than concrete implementations."

For example:

interface PricingStrategy {
double calculateFee(Ticket ticket);
}

Then:

PricingStrategy
|
+── HourlyPricing
+── WeekendPricing
+── DynamicPricing

And explain:

"This follows the Open/Closed Principle because I can introduce a new pricing strategy without modifying the core parking lot logic."

That's a very good interview statement.

6. Explain the entry flow

Now walk the interviewer through the system.

Say:

"Let me explain the vehicle entry flow."

Vehicle arrives
↓
Entry Gate
↓
ParkingLot
↓
ParkingStrategy
↓
Find compatible available spot
↓
Occupy spot
↓
Generate Ticket

Then explain:

"The ticket contains the ticket ID, vehicle, parking spot, and entry time. The ticket is stored in TicketManager, which maintains active tickets using a HashMap."

7. Explain exit flow

Then:

"For exit, the vehicle presents the ticket."

Ticket ID
↓
TicketManager
↓
Find Ticket
↓
PricingStrategy
↓
Calculate Fee
↓
PaymentStrategy
↓
Payment successful
↓
Release ParkingSpot
↓
Remove active ticket

Then mention:

"If payment fails, I won't release the parking spot and the ticket remains active."

That's a nice edge case to mention.

8. Then show your class design

At this point, show the interviewer your classes:

ParkingLot
├── List<ParkingFloor>
├── ParkingStrategy
├── PricingStrategy
└── TicketManager

ParkingFloor
└── List<ParkingSpot>

ParkingSpot
├── spotId
├── spotType
└── Vehicle

Vehicle
├── vehicleNumber
└── vehicleType

Ticket
├── ticketId
├── Vehicle
├── ParkingSpot
├── entryTime
└── exitTime

TicketManager
└── Map<String, Ticket>

PaymentStrategy
├── UpiPayment
├── CardPayment
└── CashPayment

Then start coding.

9. While coding, explain your decisions

Don't silently type for 20 minutes.

For example, when writing:

private final PricingStrategy pricingStrategy;

say:

"I'm injecting the pricing strategy here so that ParkingLot doesn't depend on a specific pricing implementation."

When writing:

Map<String, Ticket> activeTickets;

say:

"I'm using a HashMap because the ticket ID uniquely identifies a ticket and we'll frequently perform lookup by ticket ID."

This makes the interviewer understand your thinking.

10. Finish with extensibility

After coding, say:

"The design is extensible. If we add EV spots, I can introduce an EV spot type or an EV-specific spot if charging behavior is required. If pricing changes, I can add another PricingStrategy. Similarly, new payment methods can be added through PaymentStrategy without changing ParkingLot."

Then mention concurrency:

"Since multiple entry gates may allocate spots concurrently, the spot allocation and occupation operation should be atomic to prevent two vehicles from getting the same spot."

Your complete interview narration

If you want something you can actually say to the interviewer, your flow should be:

"I'll first clarify the requirements. I'll assume multiple floors, multiple vehicle types and spot types, ticket generation, pricing, payment, and multiple entry and exit gates."

"The core entities are Vehicle, ParkingSpot, ParkingFloor, ParkingLot, Ticket, EntryGate and ExitGate."

"A ParkingLot contains multiple ParkingFloors, and each floor contains multiple ParkingSpots. A spot can contain at most one vehicle. A Ticket represents a parking session and is associated with the vehicle and allocated spot."

"Next, I'll identify behaviors that are likely to change. Parking allocation, pricing, and payment can have multiple implementations, so I'll use Strategy Pattern for these."

"For example, PricingStrategy can have hourly, weekend, or dynamic pricing implementations. This keeps the ParkingLot independent of the pricing logic."

"For entry, the vehicle comes through an entry gate, the parking strategy finds a compatible available spot, the vehicle is assigned to that spot, and a ticket is generated and stored in TicketManager."

"For exit, we retrieve the ticket using its ID, calculate the fee using PricingStrategy, process the payment, and only after successful payment do we release the parking spot and remove the ticket from active tickets."

"I'm using a HashMap for active tickets because ticket ID provides direct average O(1) lookup."

"The design follows SRP because responsibilities are separated, OCP because new strategies can be added without modifying existing core logic, and DIP because ParkingLot depends on strategy interfaces rather than concrete implementations."

"For concurrent entry gates, spot allocation needs to be atomic so two vehicles cannot occupy the same spot."1. Why Strategy Pattern

Interview answer:

"I used the Strategy Pattern because parking allocation, pricing, and payment are behaviors that can change independently. Instead of putting all the logic inside ParkingLot, I define an interface and provide different implementations. This allows us to add new behavior without modifying the existing ParkingLot class."

Example:

interface PricingStrategy {
double calculateFee(Ticket ticket);
}

Then:

PricingStrategy
|
+── HourlyPricingStrategy
+── WeekendPricingStrategy
+── DynamicPricingStrategy

Key principle: Open/Closed Principle.

2. Why interface instead of abstract class?

Interview answer:

"I use an interface when I only need to define a contract and don't need to share common state or implementation between the implementations."

For example:

interface PaymentStrategy {
PaymentStatus pay(double amount);
}

We don't need common fields between:

UPI
Card
Cash

So an interface is appropriate.

When would you use an abstract class?

If implementations share common state or behavior:

abstract class Vehicle {

    protected String vehicleNumber;

    public void displayVehicleNumber() {
        System.out.println(vehicleNumber);
    }

    abstract void drive();
}

So:

Interface → contract/behavior

Abstract class → common state + common behavior + abstraction

3. What if we add EV parking spots?

Don't modify a huge ParkingLot class.

I'd introduce:

enum SpotType {
BIKE,
COMPACT,
LARGE,
EV
}

And potentially an EV-specific spot:

class EVParkingSpot extends ParkingSpot {

    public EVParkingSpot(int id) {
        super(id, SpotType.EV);
    }

    public void chargeVehicle() {
        // charging logic
    }
}

But there's an important consideration.

If EV parking introduces completely different behavior, inheritance can make sense.

If it's only another spot category, an enum may be enough.

Interview answer:

"If EV spots only differ by type, I'd add EV to SpotType. If they introduce additional behavior like charging, I'd consider a specialized EVParkingSpot or a separate charging capability."

That's a strong answer because you're not blindly using inheritance.

4. What if pricing changes?

This is exactly why we introduced:

interface PricingStrategy {
double calculateFee(Ticket ticket);
}

We can add:

HourlyPricingStrategy
WeekendPricingStrategy
DynamicPricingStrategy

without modifying:

ParkingLot

For example:

class WeekendPricingStrategy
implements PricingStrategy {

    @Override
    public double calculateFee(Ticket ticket) {
        // weekend calculation
    }
}

Interview answer:

"Pricing is a variable business rule, so I isolate it behind PricingStrategy. A new pricing rule becomes a new implementation instead of changing the core parking flow."

5. What if payment fails?

This is important.

Our current flow is:

Calculate fee
↓
Payment
↓
Success
↓
Release parking spot

If payment fails:

Calculate fee
↓
Payment FAILED
↓
Don't release spot
↓
Keep ticket active

So:

PaymentStatus status =
paymentStrategy.pay(amount);

if (status != PaymentStatus.SUCCESS) {
throw new IllegalStateException(
"Payment failed"
);
}

ticket.getParkingSpot().removeVehicle();

Interview answer:

"The spot should only be released after successful payment. If payment fails, the ticket remains active and the vehicle remains associated with the spot."

For a more advanced system, I'd also mention:

"In a production system, payment and ticket state would need transactional/idempotent handling so a retry doesn't result in double payment."

That's a good bonus point.

6. What if two vehicles try to occupy the same spot simultaneously?

This is a concurrency question.

Our basic code isn't enough because:

Thread 1 → sees spot available
Thread 2 → sees spot available
Thread 1 → parks
Thread 2 → parks

Both threads could potentially select the same spot.

We need atomicity around:

if (spot.isAvailable()) {
spot.parkVehicle(vehicle);
}

One simple Java-level solution is synchronization:

public synchronized void parkVehicle(Vehicle vehicle) {

    if (!isAvailable()) {
        throw new IllegalStateException(
                "Spot already occupied"
        );
    }

    this.vehicle = vehicle;
}

Interview answer:

"There is a race condition between checking availability and occupying the spot. I'd make the allocation operation atomic using synchronization or a suitable lock. In a distributed system, I'd additionally need database-level locking or another distributed coordination mechanism."

Don't overcomplicate this unless the interviewer asks.

7. Why HashMap for tickets?

We have:

Map<String, Ticket> activeTickets;

because our main operation is:

ticketId → Ticket

With a HashMap, average lookup is:

O(1)

Whereas with:

List<Ticket>

we would need:

for (Ticket ticket : tickets) {
if (ticket.getTicketId().equals(ticketId)) {
...
}
}

which is:

O(n)

Interview answer:

"Since ticket ID uniquely identifies a ticket and our primary operation is lookup by ticket ID, HashMap is a natural choice and provides O(1) average lookup."

8. What SOLID principles are you following?

You don't need to force all five principles into the answer.

Mention the ones that genuinely apply.

S — Single Responsibility

Each class has a focused responsibility.

ParkingSpot → manages spot state
Ticket → manages parking session
PricingStrategy → calculates fee
PaymentStrategy → handles payment
TicketManager → manages tickets
ParkingLot → coordinates the workflow
O — Open/Closed

We can add:

NewPricingStrategy
NewPaymentStrategy
NewParkingStrategy

without modifying the core classes.

D — Dependency Inversion

ParkingLot depends on:

PricingStrategy
PaymentStrategy
ParkingStrategy

rather than concrete classes like:

HourlyPricingStrategy
UpiPaymentStrategy
L and I

Don't force these into the discussion unless asked.

Interview answer:

"The main SOLID principles I'm applying here are SRP, OCP, and DIP. I keep responsibilities separated, use strategies to extend behavior, and make the high-level ParkingLot depend on abstractions rather than concrete implementations."

That's enough.

9. What if there are 100,000 parking spots?

This question is about scalability.

Our current approach:

for (ParkingFloor floor : floors) {
for (ParkingSpot spot : floor.getSpots()) {
...
}
}

could become:

O(number of spots)

for every parking request.

For 100,000 spots, we can improve it.

Instead of scanning everything, maintain indexes of available spots.

For example:

Available spots

BIKE     → Queue/PriorityQueue
COMPACT  → Queue/PriorityQueue
LARGE    → Queue/PriorityQueue
EV       → Queue/PriorityQueue

Then:

find available compact spot
↓
O(log n) / O(1)

depending on the data structure and exact requirement.

If we need the nearest spot, use a priority queue ordered by floor/spot distance.

Interview answer:

"I wouldn't scan all 100,000 spots for every request. I'd maintain indexes of available spots by type, potentially using queues or priority queues depending on whether we need nearest-spot allocation. That reduces the search cost significantly."

10. How would you support multiple entry/exit gates?

This is where we'd introduce another entity.

ParkingLot
|
+── EntryGate
+── EntryGate
+── ExitGate
+── ExitGate

For example:

class EntryGate {

    private int gateId;

    public Ticket enter(
            Vehicle vehicle,
            ParkingLot parkingLot) {

        return parkingLot.parkVehicle(vehicle);
    }
}

And:

class ExitGate {

    private int gateId;

    public double exit(
            String ticketId,
            ParkingLot parkingLot,
            PaymentStrategy paymentStrategy) {

        return parkingLot.exitVehicle(
                ticketId,
                paymentStrategy
        );
    }
}

But there's another scalability issue.

If multiple gates operate simultaneously, we need thread-safe spot allocation.

So the interviewer might follow up:

"What if two entry gates request the same spot?"

Then you'd bring up the concurrency solution from question 6.

Interview answer:

"I'd model entry and exit gates as separate entities. They would interact with the central parking service for allocation and ticket processing. Since multiple gates can operate concurrently, spot allocation needs to be thread-safe."