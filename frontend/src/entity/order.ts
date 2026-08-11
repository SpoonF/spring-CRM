import type { ClientInterface } from "./client";
import type { Entity } from "./entity";
import type { OrderItemInterface } from "./order_item";

export interface OrderInterface extends Entity {
    price: number,
    client: ClientInterface,
    orderItems: OrderItemInterface[],
    updatedAt: Date,
    createdAt: Date,
}