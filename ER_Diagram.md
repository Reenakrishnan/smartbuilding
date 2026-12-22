
# IoT Smart Building Energy and Occupancy Monitor
## Entity Relationship Diagram

```mermaid
erDiagram

    BUILDING ||--o{ ZONE : contains
    ZONE ||--o{ DEVICE : has
    DEVICE ||--o{ READING : generates

    DEVICE ||--o{ DEVICE_THRESHOLD_RULE : assigned
    THRESHOLD_RULE ||--o{ DEVICE_THRESHOLD_RULE : applies

    DEVICE_THRESHOLD_RULE ||--o{ ALERT : triggers

    DEVICE ||--o{ WORK_ORDER : requires
    TECHNICIAN o|--o{ WORK_ORDER : handles

    BUILDING {
        int building_id PK
        varchar building_name
        varchar address
        varchar city
    }

    ZONE {
        int zone_id PK
        int building_id FK
        varchar zone_name
        int floor_number
        varchar description
    }

    DEVICE {
        int device_id PK
        int zone_id FK
        varchar device_name
        varchar serial_number
        enum device_type
        enum status
        timestamp installed_at
        timestamp last_seen_at
    }

    TECHNICIAN {
        int technician_id PK
        varchar technician_name
        varchar email
        varchar phone
        enum availability
    }

    THRESHOLD_RULE {
        int rule_id PK
        varchar rule_name
        enum metric_type
        enum comparison_operator
        decimal threshold_value
        varchar unit
        enum severity
    }

    DEVICE_THRESHOLD_RULE {
        int device_id PK, FK
        int rule_id PK, FK
        timestamp assigned_at
    }

    READING {
        bigint reading_id PK
        int device_id FK
        enum metric_type
        decimal reading_value
        varchar unit
        datetime recorded_at
    }

    ALERT {
        int alert_id PK
        int device_id FK
        int rule_id FK
        varchar alert_message
        enum severity
        enum status
        datetime triggered_at
    }

    WORK_ORDER {
        int work_order_id PK
        int device_id FK
        int technician_id FK
        varchar title
        text description
        enum priority
        enum status
        timestamp created_at
        datetime assigned_at
        datetime closed_at
    }
```
