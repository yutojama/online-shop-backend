# ADR-001: Use Hexagonal Architecture

## Context
The project needs to separate business logic
from frameworks and external technologies.

## Decision
Use Hexagonal Architecture with:
- Domain
- Application
- Infrastructure
- Presentation

## Consequences
- Business logic is independent of Spring.
- Infrastructure can be replaced more easily.
- Additional interfaces and mapping code are required.