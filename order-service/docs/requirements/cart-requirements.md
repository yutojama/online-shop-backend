# Cart Requirements & Traceability

## Domain table
| ID         | Requirement                                                                                    | Implementation        | Test                                              | Status |
|------------|------------------------------------------------------------------------------------------------|-----------------------|---------------------------------------------------|--------|
| CR-DOM-001 | A user can add products to their cart.                                                         | `Cart.addItem()`      | `shouldAddItemToCart()`                           | Done   |
| CR-DOM-002 | A user can update the quantity of a cart item.                                                 | `Cart.updateItem()`   | `shouldUpdateItemQuantity()`                      | Done   |
| CR-DOM-003 | A user can remove an item from their cart.                                                     | `Cart.removeItem()`   | `shouldRemoveItemFromCart()`                      | Done   |
| CR-DOM-004 | A user cannot add more items than are available in stock.                                      | `Cart.addItem()`      | `shouldRejectQuantityAboveAvailableStock()`       | Done   |
| CR-DOM-005 | A user cannot add invalid quantity.                                                            | `Cart.addItem()`      | `shouldRejectInvalidQuantity()`                   | Done   |
| CR-DOM-006 | A user can retrieve items in cart.                                                             | `Cart.getCartItems()` | `shouldGetCartItems()`                            | Done   |
| CR-DOM-007 | A user can retrieve item by cart item id.                                                      | `Cart.getCartItem()`  | `shouldGetCartItem()`                             | Done   |
| CR-DOM-008 | A user cannot retrieve item with wrong id.                                                     | `Cart.getCartItem()`  | `shouldRejectGetCartItemWithWrongId()`            | Done   |
| CR-DOM-009 | A user cannot update item more than available.                                                 | `Cart.updateItem()`   | `shouldRejectUpdateQuantityAboveAvailableStock()` | Done   |
| CR-DOM-010 | A user cannot update invalid quantity.                                                         | `Cart.updateItem()`   | `shouldRejectUpdateInvalidQuantity()`             | Done   |
| CR-DOM-011 | A user can clear his cart.                                                                     | `Cart.clearCart()`    | `shouldClearCart()`                               | Done   |
| CR-DOM-012 | When cart item already exists with the same item and product id, add item should add quantity. | `Cart.addItem()`      | `shouldAddCartItemQuantity()`                     | Done   |

## Application table
| ID         | Requirement                                             | Implementation                                   | Test                                 | Status  |
|------------|---------------------------------------------------------|--------------------------------------------------|--------------------------------------|---------|
| CR-APP-001 | A user must be able to create a cart.                   | `CreateCartService` / unique database constraint | `shouldCreateCartForUser()`          | Done    |
| CR-APP-002 | A user must not have more than one cart.                | `CreateCartService` / unique database constraint | `shouldNotCreateSecondCartForUser()` | Done    |
| CR-APP-003 | A user can view their cart.                             | `GetCartService`                                 | `shouldReturnCurrentUserCart()`      | Done    |
| CR-APP-004 | A user can only access cart, when existing.             | `GetCartService`                                 | `shouldThrowException()`             | Done    |
| CR-APP-005 | A user can add an item to their cart.                   | `AddCartItemService`                             | `shouldAddItemToCart()`              | Done    |
| CR-APP-006 | A user can update the quantity of a cart item.          | `UpdateCartItemService`                          | `shouldUpdateCartItemQuantity()`     | Done    |
| CR-APP-007 | A user can remove an item from their cart.              | `RemoveCartItemService`                          | `shouldRemoveItemFromCart()`         | Done    |
| CR-APP-008 | A user can clear their cart.                            | `ClearCartService`                               | `shouldCreateCartForUser()`          | Done    |
| CR-APP-009 | A user can delete their cart.                           | `DeleteCartService`                              | `shouldDeleteCart()`                 | Done    |

## Integration table
| ID         | Requirement                                       | Implementation           | Test                          | Status   |
|------------|---------------------------------------------------|--------------------------|-------------------------------|----------|
| CR-INF-001 | A cart service can get cart entity from database. | `CartPersistenceAdapter` | `shouldGetCartFromDatabase()` | Pending  |
| CR-INF-002 | A cart service can save cart into database.       | `CartPersistenceAdapter` | `shouldSaveCartToDatabase()`  | Pending  |
| CR-INF-003 | A cart can get product item by item id.           | `ProductAdapter`         | `shouldGetProductItem()`      | Pending  |

## Presentation table
| ID         | Requirement                                      | Implementation                      | Test                       | Status  |
|------------|--------------------------------------------------|-------------------------------------|----------------------------|---------|
| CR-PRE-001 | User can add an item through REST.               | `CartItemController.addCartItem`    | `shouldAddItemToCart()`    | Done    |
| CR-PRE-002 | User can update cart item quantity through REST. | `CartItemController.updateCartItem` | `shouldUpdateItemToCart()` | Pending |
| CR-PRE-003 | User can remove an item from cart through REST.  | `CartItemController.removeCartItem` | `shouldRemoveItemToCart()` | Pending |
| CR-PRE-004 | User can clear cart through REST.                | `CartItemController.clearCart`      | `shouldClearCart()`        | Pending |
| CR-PRE-004 | User can delete cart through REST.               | `CartItemController.deleteCart`     | `shouldDeleteCart()`       | Pending |