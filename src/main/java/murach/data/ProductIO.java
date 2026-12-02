package murach.data;

import java.io.*;
import java.util.*;
import murach.business.Product;

public class ProductIO {

    public static Product getProduct(String code, String filepath) {
        try {
            File file = new File(filepath);
            if (file.exists()) {
                BufferedReader in = new BufferedReader(new FileReader(file));
                String line = in.readLine();
                while (line != null) {
                    StringTokenizer t = new StringTokenizer(line, "|");
                    if (t.countTokens() >= 3) {
                        String productCode = t.nextToken();
                        if (code.equalsIgnoreCase(productCode)) {
                            String description = t.nextToken();
                            double price = Double.parseDouble(t.nextToken());
                            Product p = new Product();
                            p.setCode(code);
                            p.setDescription(description);
                            p.setPrice(price);
                            in.close();
                            return p;
                        }
                    }
                    line = in.readLine();
                }
                in.close();
            }
        } catch (IOException e) {
            System.err.println(e);
        }

        // Fallback mặc định nếu không đọc được file
        if ("8601".equalsIgnoreCase(code)) {
            return new Product("8601", "86 (the band) - True Life Songs and Pictures", 14.95);
        } else if ("pf01".equalsIgnoreCase(code)) {
            return new Product("pf01", "Paddlefoot - The first CD", 12.95);
        } else if ("pf02".equalsIgnoreCase(code)) {
            return new Product("pf02", "Paddlefoot - The second CD", 14.95);
        } else if ("jr01".equalsIgnoreCase(code)) {
            return new Product("jr01", "Joe Rut - Genuine Wood Grained Finish", 14.95);
        }
        return null;
    }

    public static ArrayList<Product> getProducts(String filepath) {
        ArrayList<Product> products = new ArrayList<Product>();
        File file = new File(filepath);
        if (file.exists()) {
            try {
                BufferedReader in = new BufferedReader(new FileReader(file));
                String line = in.readLine();
                while (line != null) {
                    StringTokenizer t = new StringTokenizer(line, "|");
                    if (t.countTokens() >= 3) {
                        String code = t.nextToken();
                        String description = t.nextToken();
                        double price = Double.parseDouble(t.nextToken());
                        Product p = new Product();
                        p.setCode(code);
                        p.setDescription(description);
                        p.setPrice(price);
                        products.add(p);
                    }
                    line = in.readLine();
                }
                in.close();
                return products;
            } catch (IOException e) {
                System.err.println(e);
            }
        }
        // Fallback
        products.add(new Product("8601", "86 (the band) - True Life Songs and Pictures", 14.95));
        products.add(new Product("pf01", "Paddlefoot - The first CD", 12.95));
        products.add(new Product("pf02", "Paddlefoot - The second CD", 14.95));
        products.add(new Product("jr01", "Joe Rut - Genuine Wood Grained Finish", 14.95));
        return products;
    }
}
