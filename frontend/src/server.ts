import type { ClientInterface } from "./entity/client";
import store from "./store"

export default {
    getOne: async (id: number): Promise<ClientInterface> => {
        return await fetch(store.apiPath + '/clients/' + id)
            .then(response => response.json());
    }
}