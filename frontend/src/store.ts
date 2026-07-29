import ClientsPage from "./pages/clients/clinets";
import ProductsPage from "./pages/products/products";
import { Route, Router } from "./router";

export default {
    router: new Router([
        new Route("Clients", "/clients", ClientsPage , [

        ]),
        new Route("Products", "/products", ProductsPage , [

        ])
    ]),
    apiPath: 'http://localhost:8080/api/v1',
}