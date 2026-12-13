# MedCoreBackend database model

Source of truth: JPA entity classes. Names below are Java properties. Solid lines represent owning associations. Dotted lines indicate ID references without JPA associations. Optional ends are conservative where constraints are implicit. This is a mapping inventory, not a dump of a deployed database.

6 entities · 3 relationships · 0 join or collection tables

## Relationship map

```mermaid
erDiagram
    BillItem }o--o| Bill : bill
    Bill }o..o| Patient : patientId
    Bill }o..o| Doctor : doctorId
    ChargesList
    HospitalProfile
```

## Field diagrams

PK marks the identifier. Collection and object references appear above. Default table names depend on the configured naming strategy.

```mermaid
erDiagram
    Bill {
        Long id PK
        Long patientId
        Long doctorId
        Double totalAmount
        String pdfPath
        LocalDateTime createdDate
    }
    BillItem {
        Long id PK
        String itemName
        Float cost
    }
    ChargesList {
        Long id PK
        String itemName
        Float value
    }
    Doctor {
        Long id PK
        String name
        String specialization
        Double consultationFee
        Boolean isActive
    }
```

```mermaid
erDiagram
    HospitalProfile {
        Long id PK
        String name
        String address
        String phone
    }
    Patient {
        Long id PK
        String name
        Integer age
        String gender
        String address
        String phone
        LocalDate registeredDate
    }
```
