import ClientsCreatePage from "./pages/clients/clients_create";
import ClientsPage from "./pages/clients/clinets";
import ProductsPage from "./pages/products/products";
import ProductsCreatePage from "./pages/products/products_create";
import { Route, Router } from "./router";

export default {
    router: new Router([
        new Route("Clients", "/clients", ClientsPage , [
            new Route("Client Add", "/create", ClientsCreatePage),
            new Route("Client Update", "/{id}/update", ClientsCreatePage),
        ]),
        new Route("Products", "/products", ProductsPage , [
            new Route("Product Add", "/create", ProductsCreatePage),
        ])
    ]),
    apiPath: 'http://localhost:8080/api/v1',
}