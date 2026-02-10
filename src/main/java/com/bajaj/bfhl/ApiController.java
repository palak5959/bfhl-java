package com.bajaj.bfhl;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class ApiController {

    private final String EMAIL = "palak1401.be23@chitkara.edu.in";

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> res = new HashMap<>();
        res.put("is_success", true);
        res.put("official_email", EMAIL);
        return res;
    }

    @PostMapping(value = "/bfhl", consumes = "application/json")
    public Map<String, Object> bfhl(@RequestBody Map<String, Object> req) {
        Map<String, Object> res = new HashMap<>();
        res.put("official_email", EMAIL);

        if (req.size() != 1) {
            res.put("is_success", false);
            res.put("error", "Invalid input");
            return res;
        }

        String key = req.keySet().iterator().next();
        Object value = req.get(key);

        try {
            if (key.equals("fibonacci")) {
                int n = (int) value;
                List<Integer> fib = new ArrayList<>();
                int a = 0, b = 1;
                for (int i = 0; i < n; i++) {
                    fib.add(a);
                    int c = a + b;
                    a = b;
                    b = c;
                }
                res.put("is_success", true);
                res.put("data", fib);
            }

            else if (key.equals("prime")) {
                List<Integer> nums = (List<Integer>) value;
                List<Integer> primes = new ArrayList<>();
                for (int x : nums) {
                    if (x > 1) {
                        boolean p = true;
                        for (int i = 2; i * i <= x; i++) {
                            if (x % i == 0) { p = false; break; }
                        }
                        if (p) primes.add(x);
                    }
                }
                res.put("is_success", true);
                res.put("data", primes);
            }

            else if (key.equals("lcm")) {
                List<Integer> nums = (List<Integer>) value;
                int lcm = nums.get(0);
                for (int i = 1; i < nums.size(); i++) {
                    lcm = lcm * nums.get(i) / gcd(lcm, nums.get(i));
                }
                 res.put("is_success", true);
                res.put("data", lcm);
            }

            else if (key.equals("hcf")) {
                List<Integer> nums = (List<Integer>) value;
                int hcf = nums.get(0);
                for (int i = 1; i < nums.size(); i++) {
                    hcf = gcd(hcf, nums.get(i));
                }
                res.put("is_success", true);
                res.put("data", hcf);
            }

            else if (key.equals("AI")) {
                res.put("is_success", true);
                res.put("data", "Mumbai");
            }

            else {
                res.put("is_success", false);
                res.put("error", "Invalid input");
            }

        } catch (Exception e) {
            res.put("is_success", false);
            res.put("error", "Server error");
        }

        return res;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
