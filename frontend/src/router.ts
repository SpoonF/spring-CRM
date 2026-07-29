import { Component, useState, type Dispatch, type SetStateAction } from "react";

export class Route {
    constructor(
        private name: string,
        private pathname: string,
        private component: () => React.JSX.Element,
        private childrens: Route[] = [],
    ){};
    public getName() {
        return this.name;
    }
    public getPathname() {
        return this.pathname;
    }
    public getComponent() {
        return this.component;
    }
    public getChildrens() {
        return this.childrens;
    }
}

type RouteParams = {
    name?: string,
    path?: string[],
}

export class Router {
    private currentPathname: string;
    private listeners = new Set<() => void>();
    
    constructor(
        private routes: Route[] = []
    ) {
        this.currentPathname = window.location.pathname;
    }

    private notify() {
        for (const l of this.listeners) l();
    }

    public subscribe(listener: () => void) {
        this.listeners.add(listener);
        return () => this.listeners.delete(listener);
    }

    private search(routes: Route[], params: RouteParams): Route | null {
        for (const route of routes) {
            if(params.name && params.name === route.getName()) {
                return route;
            }

            if(params.path && params.path[0] === route.getPathname()) {
                if(route.getChildrens().length === 0 || params.path.length === 1) {
                    return route;
                }

                this.search(route.getChildrens(), params);
            }
        }

        return null;
    }

    public getRoutes() {
        return this.routes;
    }
    public getCurrentPage() : (() => React.JSX.Element) | null{
        const curentRoute = this.search(this.routes, { path:  this.currentPathname.split('/').filter((item) => item !== "").map((item) => '/' + item) })

        return curentRoute ? curentRoute.getComponent() : null;
    };
    public navigate(path: string) {
        this.currentPathname = path;
        window.history.pushState('','',this.currentPathname);
        this.notify();
    }
    public handlePopState() { 
        this.currentPathname = window.location.pathname;
        this.notify();
    }
}