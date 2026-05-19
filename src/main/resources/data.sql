-- Seed data for the SCF bug-hunt demo.
-- Inserted automatically on startup by spring.jpa.defer-datasource-initialization.

INSERT INTO supplier (id, name, tax_id, contact_email) VALUES
    (1, 'Fournos Olympia',     'EL123456789', 'finance@fournosolympia.gr'),
    (2, 'OliveGrove Producers', 'EL987654321', 'ap@olivegrove.gr'),
    (3, 'Aegean Dairy',         'EL555000111', 'billing@aegeandairy.gr');

INSERT INTO invoice (id, invoice_number, amount, due_date, status, supplier_id) VALUES
    (1, 'INV-2026-0001', 100000.00, '2026-08-05', 'PENDING',  1),
    (2, 'INV-2026-0002',  45200.00, '2026-07-22', 'APPROVED', 1),
    (3, 'INV-2026-0003',  78900.00, '2026-09-10', 'APPROVED', 2),
    (4, 'INV-2026-0004',  12000.00, '2026-06-01', 'FINANCED', 3),
    (5, 'INV-2026-0005',  33500.00, '2026-08-30', 'PENDING',  3);
