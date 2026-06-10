# Design Notes

## Why ArrayList instead of a plain array?

Arrays have a fixed size that you declare upfront. You'd have to guess how many students or courses the system will hold, which is unrealistic. If you guess too low, the array is full and you can't add more. If you guess too high, you're wasting memory.

`ArrayList` is a resizable list that grows as you add elements. It gives you `.add()`, `.size()`, for-each iteration, and easy access by index — all without managing the underlying array yourself. For a system where students and courses are added dynamically at runtime, ArrayList is the obvious choice. There's no meaningful downside here compared to arrays for data at this scale.

---

## Where static members are used and why

`IdGenerator` uses static counters (`studentIdCounter`, `courseIdCounter`, `enrollmentIdCounter`) and static methods (`getNextStudentId()`, etc.). They're static because there should only ever be one sequence of IDs for the whole application — not one per object.

If they were instance fields, each `new IdGenerator()` would reset the counters to 1 and you'd end up issuing duplicate IDs. Static ensures the counters live at the class level, shared across all code that calls the generator.

`AppConstants` and `MenuOptions` are also all-static: they hold constant values that any class needs access to. Making them static means you call `AppConstants.LINE` directly without creating an object, which is the right pattern for utility/constants classes.

---

## Where inheritance is used and what was gained from it

`Person` is the base class capturing the fields that every person in the system shares: `id`, `firstName`, `lastName`, `email`. It also provides a default `getDisplayName()` implementation.

`Student` extends `Person`, adding only the student-specific fields: `batch` and `active`. It overrides `getDisplayName()` to prepend the batch name. If we later added a `Trainer` or `Staff` class, it would extend `Person` too and pick up those four shared fields for free.

The concrete benefit here:
- No duplicated field declarations across entity types.
- `getDisplayName()` can be called on a `Person` reference and the right version runs automatically (polymorphism).
- Adding a new role in the future means extending `Person`, not copying code.

It also makes the intent clear: a `Student` is a `Person` with additional attributes, not an unrelated entity that happens to have the same fields.
