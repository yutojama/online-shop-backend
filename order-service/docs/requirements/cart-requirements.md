# Cart Requirements & Traceability

## Domain table
| ID         | Requirement                                                             | Implementation                                   | Test                                          | Status  |
|------------|-------------------------------------------------------------------------|--------------------------------------------------|-----------------------------------------------|---------|
| CR-DOM-001 | A user can add products to their cart.                                  | `Cart.addItem()`                                 | `shouldAddItemToCart()`                       | Pending |
| CR-DOM-002 | A user can update the quantity of a cart item.                          | `Cart.updateItem()`                              | `shouldUpdateItemQuantity()`                  | Pending |
| CR-DOM-003 | A user can remove an item from their cart.                              | `Cart.removeItem()`                              | `shouldRemoveItemFromCart()`                  | Pending |
| CR-DOM-004 | A user cannot add more items than are available in stock.               | `Cart.addItem()`                                 | `shouldRejectQuantityAboveAvailableStock()`   | Pending |

## Application table
| ID         | Requirement                                                             | Implementation                                   | Test                                          | Status  |
|------------|-------------------------------------------------------------------------|--------------------------------------------------|-----------------------------------------------|---------|
| CR-APP-001 | A user must not have more than one cart.                                | `CreateCartService` / unique database constraint | `shouldNotCreateSecondCartForUser()`          | Done    |
| CR-APP-002 | A user can view their cart.                                             | `GetCartService`                                 | `shouldReturnCurrentUserCart()`               | Pending |
| CR-APP-003 | A user can only access their own cart.                                  | `CartRepository.findByIdAndUserId()`             | `shouldNotReturnAnotherUsersCart()`           | Pending |

