import type { Entity } from "./entity";

export interface ProductInterface extends Entity {
    name: string,
    price: number
};