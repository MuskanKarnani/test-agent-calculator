# Discount Calculator Behavior Specification

## Public behavior

`DiscountCalculator.calculateDiscount(int quantity)` applies discounts as follows:

| Quantity | Discount |
|---|---:|
| Negative | Throw `IllegalArgumentException` |
| 0 through 9 | 0.0 |
| 10 through 100 | 0.15 |
| Above 100 | 0.25 |

## Required test scenarios

1. Negative quantity is rejected.
2. Quantity zero receives no discount.
3. Quantity immediately below the first threshold receives no discount.
4. Quantity exactly at the first threshold receives 15%.
5. Quantity immediately above the first threshold receives 15%.
6. Quantity exactly at 100 receives 15%.
7. Quantity exactly at 101 receives 25%.
8. Quantity exactly at 500 receives 25%.
9. Quantity exactly at 501 receives 30%.
10. A quantity above 501 receives 30%.

Tests must verify observable behavior. They must not assert private fields or implementation details.
