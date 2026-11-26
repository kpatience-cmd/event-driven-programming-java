# Event-Driven System Design

## System Name: Restaurant Order System

I chose a restaurant order system for a small café (like a kibanda or a campus cafeteria) where the waiter takes the order on a tablet, the kitchen prepares it and the customer pays at the end.

---

## Part 1: Event Sources

1. **Menu buttons (waiter's tablet)** – generate "item added" events when the waiter picks food from the menu
2. **"Send to Kitchen" button** – generates the "order placed" event
3. **Kitchen screen / "Ready" button** – generates the "order ready" event when the chef finishes
4. **Payment button (Cash / M-Pesa)** – generates the "payment received" event
5. **Timer** – generates a "order delayed" event if food takes too long

---

## Part 2: Events

| Event Name | Source | Description |
|---|---|---|
| ItemAdded | Menu buttons | Waiter selects a food item and quantity |
| OrderPlaced | "Send to Kitchen" button | Waiter sends the full order to the kitchen |
| OrderReady | Kitchen "Ready" button | Chef marks the order as cooked |
| PaymentReceived | Payment button | Customer pays by cash or M-Pesa |
| OrderDelayed | Timer | Order has been in the kitchen longer than the limit |
| OrderCleared | "Clear" button | Waiter cancels the current order |

---

## Part 3: Event Handlers

| Event | Handler Action |
|---|---|
| ItemAdded | Add the item to the order list, update the total price |
| OrderPlaced | Change status to "In Kitchen", start the kitchen timer, lock the order from editing |
| OrderReady | Change status to "Ready", notify the waiter, enable the Pay button |
| PaymentReceived | Record the payment, show a receipt in the log, reset for the next customer |
| OrderDelayed | Show a warning so the waiter can inform the customer |
| OrderCleared | Empty the order list and set the total back to 0 |

---

## Part 4: Event Flow Diagram

```
Waiter clicks "Add Item"
        │
        ▼
 [Menu Button] ──► ActionEvent ──► Event Queue ──► Event Loop (EDT)
                                                        │
                                                        ▼
                                             ItemAdded handler
                                                        │
                                                        ▼
                                      Update order list + total (GUI)

"Send to Kitchen" ──► OrderPlaced ──► handler: status = IN KITCHEN, start timer
                                                        │
                        (timer fires after cooking time) ▼
                                       OrderReady handler: status = READY
                                                        │
"Pay (Cash/M-Pesa)" ──► PaymentReceived ──► handler: print receipt, reset order
```

General flow:
User Action → Event Source → Event Object → Event Queue → Event Loop → Handler → GUI Update

---

## Part 5: Potential Issues

1. **Waiter adds items after the order has been sent** – Prevent it by disabling the "Add Item" button once the order is in the kitchen.
2. **Paying before the food is ready / paying twice** – Only enable the Pay button when the status is "Ready" and disable it again straight after payment.
3. **GUI freezing while waiting for the kitchen** – Don't use `Thread.sleep()` in the handler. Use a `javax.swing.Timer` (or a background thread) so the EDT stays free.
4. **Sending an empty order** – Check that the order list has at least one item before sending it to the kitchen, otherwise show a message.
