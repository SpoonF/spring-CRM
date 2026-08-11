import ClientFormPage from "./pages/clients/client_form";
import ClientsPage from "./pages/clients/clinets";
import ProductsPage from "./pages/products/products";
import ProductFormPage from "./pages/products/product_form";
import { Route, Router } from "./router";

export default {
    router: new Router([
        new Route("Clients", "/clients", ClientsPage , [
            new Route("Client Add", "/create", ClientFormPage),
            new Route("Client Update", "/{id}/update", ClientFormPage, [], {hidden: true}),
        ]),
        new Route("Products", "/products", ProductsPage , [
            new Route("Product Add", "/create", ProductFormPage),
            new Route("Product Update", "/{id}/create", ProductFormPage, [], {hidden: true}),
        ])
    ]),
    apiPath: 'http://localhost:8080/api/v1',
}