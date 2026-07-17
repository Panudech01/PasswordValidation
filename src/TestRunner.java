// ดูโจทย์ วิธีทำใน README.md
// หน้าที่ของคุณ: ออกแบบ test เอง แล้วเติม check(...) ให้ครบทุก branch
public class TestRunner {

    static int pass = 0, fail = 0;

    static void check(String name, boolean ok) {
        if (ok) { pass++; System.out.println("  [PASS] " + name); }
        else    { fail++; System.out.println("  [FAIL] " + name); }
    }

    public static void main(String[] a) {
        boolean ea = false;
        assert ea = true;
        if (!ea) System.out.println("** คำเตือน: assertion ปิดอยู่ รันด้วย  java -ea TestRunner **");

        System.out.println("== Password Validation ==");

        // ตัวอย่าง assertion ปกติ (ตัวแทนกลุ่ม valid)
        check("'Abcdef12' valid", PasswordValidator.validate("Abcdef12")== true);

        // ตัวอย่างแพตเทิร์นทดสอบ "ต้อง throw" ด้วย try/catch
        boolean threw = false;
        try { PasswordValidator.validate(null); }
        catch (IllegalArgumentException e) { threw = true; }
        check("null -> throws IllegalArgumentException", threw == true);

        // TODO: R2 - boundary ความยาว (เช่น 7, 8, 20, 21)
        check("pw len = 8", PasswordValidator.validate("aaA12546")== true);
        check("pw len < 8", PasswordValidator.validate("aaA1256")== false);
        check("pw len > 20", PasswordValidator.validate("12548aaA1256125431525")== false);
    
        check("pw no Upper", PasswordValidator.validate("aaaa1254698")== false);
        
         check("pw no Lower", PasswordValidator.validate("AAAA1254698")== false);
        
         check("pw no number", PasswordValidator.validate("aaaaWEQAadw")== false);
        
         check("pw no space", PasswordValidator.validate("aaA1 2546")== false);
        // TODO: boundary อื่นๆ ที่คุณคิดว่าจำเป็น
        
        
        System.out.println("==================================");
        System.out.printf("PASS %d / FAIL %d%n", pass, fail);
        System.out.println("==================================");
        System.exit(fail == 0 ? 0 : 1);
    }
}
