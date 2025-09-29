package edu.miu.cs.cs489appsd.lab1.productmgmtapp;

import edu.miu.cs.cs489appsd.lab1.productmgmtapp.model.Product;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;

public class ProductMgmtApp {

    public static void main(String[] args) {
        // TODO: Replace with the company’s actual data if you have a spec sheet.
        Product[] products = new Product[] {
            new Product(1001, "Acer Aspire 5", LocalDate.of(2024, 9, 15), 25, new BigDecimal("549.99")),
            new Product(1002, "Lenovo IdeaPad 5", LocalDate.of(2025, 1, 12), 18, new BigDecimal("699.00")),
            new Product(1003, "HP Pavilion 15", LocalDate.of(2024, 11, 5), 40, new BigDecimal("629.50")),
            new Product(1004, "Apple MacBook Air", LocalDate.of(2025, 2, 2), 12, new BigDecimal("999.00")),
            new Product(1005, "Dell Inspiron 14", LocalDate.of(2024, 12, 20), 33, new BigDecimal("619.99"))
        };

        printProducts(products);
    }

    /**
     * Prints the given products sorted by:
     *  - Product Name ascending, then
     *  - Unit Price descending
     * in JSON, XML, and CSV formats.
     */
    public static void printProducts(Product[] products) {
        Product[] sorted = Arrays.copyOf(products, products.length);
        Arrays.sort(sorted, Comparator
                .comparing(Product::getName, Comparator.nullsLast(String::compareToIgnoreCase))
                .thenComparing(Product::getUnitPrice, Comparator.nullsLast(Comparator.reverseOrder()))
        );

        System.out.println("==== JSON ====");
        System.out.println(toJson(sorted));
        System.out.println();

        System.out.println("==== XML ====");
        System.out.println(toXml(sorted));
        System.out.println();

        System.out.println("==== CSV ====");
        System.out.println(toCsv(sorted));
    }

    // ---- Helpers: JSON, XML, CSV (no external libraries) ----

    private static String toJson(Product[] products) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < products.length; i++) {
            Product p = products[i];
            sb.append("  {\n");
            sb.append("    \"productId\": ").append(n(p.getProductId())).append(",\n");
            sb.append("    \"name\": ").append(s(p.getName())).append(",\n");
            sb.append("    \"dateSupplied\": ").append(s(fmtDate(p.getDateSupplied()))).append(",\n");
            sb.append("    \"quantityInStock\": ").append(n(p.getQuantityInStock())).append(",\n");
            sb.append("    \"unitPrice\": ").append(s(p.getUnitPrice() != null ? p.getUnitPrice().toPlainString() : null)).append("\n");
            sb.append("  }");
            if (i < products.length - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }

    private static String toXml(Product[] products) {
        StringBuilder sb = new StringBuilder();
        sb.append("<products>\n");
        for (Product p : products) {
            sb.append("  <product>\n");
            tag(sb, "productId", n(p.getProductId()));
            tag(sb, "name", escXml(str(p.getName())));
            tag(sb, "dateSupplied", escXml(fmtDate(p.getDateSupplied())));
            tag(sb, "quantityInStock", n(p.getQuantityInStock()));
            tag(sb, "unitPrice", p.getUnitPrice() != null ? escXml(p.getUnitPrice().toPlainString()) : null);
            sb.append("  </product>\n");
        }
        sb.append("</products>");
        return sb.toString();
    }

    private static String toCsv(Product[] products) {
        StringBuilder sb = new StringBuilder();
        sb.append("productId,name,dateSupplied,quantityInStock,unitPrice\n");
        for (Product p : products) {
            sb.append(csv(n(p.getProductId()))).append(",");
            sb.append(csv(str(p.getName()))).append(",");
            sb.append(csv(fmtDate(p.getDateSupplied()))).append(",");
            sb.append(csv(n(p.getQuantityInStock()))).append(",");
            sb.append(csv(p.getUnitPrice() != null ? p.getUnitPrice().toPlainString() : "")).append("\n");
        }
        return sb.toString();
    }

    // ---- Small utilities ----

    private static final DateTimeFormatter ISO = DateTimeFormatter.ISO_LOCAL_DATE;

    private static String fmtDate(LocalDate d) { return d == null ? null : ISO.format(d); }
    private static String str(Object o) { return o == null ? "" : o.toString(); }
    private static String n(Number n) { return n == null ? "null" : String.valueOf(n); }

    private static String s(String v) {
        if (v == null) return "null";
        // Minimal JSON string escaper
        String escaped = v.replace("\\", "\\\\").replace("\"", "\\\"");
        return "\"" + escaped + "\"";
    }

    private static void tag(StringBuilder sb, String name, String valueOrNull) {
        if (valueOrNull == null || "null".equals(valueOrNull)) {
            sb.append("    <").append(name).append("/>\n");
        } else {
            sb.append("    <").append(name).append(">")
              .append(valueOrNull)
              .append("</").append(name).append(">\n");
        }
    }

    private static String escXml(String v) {
        if (v == null) return null;
        return v.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&apos;");
    }

    private static String csv(String v) {
        if (v == null) v = "";
        // Quote if needed
        if (v.contains(",") || v.contains("\"") || v.contains("\n")) {
            v = "\"" + v.replace("\"", "\"\"") + "\"";
        }
        return v;
    }
}