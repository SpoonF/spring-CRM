import type { Entity } from "./entity";
import type { ProductInterface } from "./product";

export interface OrderItemInterface extends Entity {
    quantity: number,
    price: number,
    product: ProductInterface
}