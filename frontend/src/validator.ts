import type { Entity } from "./entity/entity";

interface ValidateRulesInterface<T> {
    attributeName: keyof T,
    rules: { check: (value: any) => boolean, errorMessage: string }[]
}

interface ValidateErrorInterface<T> {
    attributeName: keyof T,
    errorMessage: string
}

export class Validator<T extends Entity> {
    private rules: ValidateRulesInterface<T>[] = [];
    private errors: ValidateErrorInterface<T>[] = [];

    public addRules(rule: ValidateRulesInterface<T>): Validator<T> {
        this.rules.push(rule);
        return this;
    }

    public validate(object: T): boolean {
        this.errors = [];
        this.rules.forEach(rule => {

            rule.rules.forEach(({ check, errorMessage }) => {
                if(!check(object[rule.attributeName])) {
                    this.errors.push({
                        attributeName: rule.attributeName,
                        errorMessage
                    })
                }
            })

        })
        return !!this.errors;
    }

    public getErrors(): ValidateErrorInterface<T>[] {
        return this.errors;
    }


}