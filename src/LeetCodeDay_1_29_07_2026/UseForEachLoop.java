package LeetCodeDay_1_29_07_2026;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class UseForEachLoop {

    int slNo;
    String loanPurpose;
    BigDecimal loanAmount;
    String loanType;
    String bankName;

    public void setSlNo(int slNo) {
        this.slNo = slNo;
    }

    public void setLoanPurpose(String loanPurpose) {
        this.loanPurpose = loanPurpose;
    }

    public void setLoanAmount(BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public static void main(String[] args) {

        List<Object[]> rows = new ArrayList<>();
        List<UseForEachLoop> list = new ArrayList<>();

        // Sample data
        rows.add(new Object[]{
            "Agriculture",
            new BigDecimal("50000"),
            "KCC",
            "SBI Bank"
        });

        rows.add(new Object[]{
            "Business",
            new BigDecimal("100000"),
            "Term Loan",
            null
        });

        int SlNo = 1;

        for (Object[] r : rows) {

            UseForEachLoop dto = new UseForEachLoop();

            dto.setSlNo(SlNo++);
            dto.setLoanPurpose((String) r[0]);
            dto.setLoanAmount((BigDecimal) r[1]);
            dto.setLoanType((String) r[2]);
            dto.setBankName(r[3] != null ? (String) r[3] : "-");

            list.add(dto);
        }

        for (UseForEachLoop dto : list) {
            System.out.println(
                dto.slNo + " | " +
                dto.loanPurpose + " | " +
                dto.loanAmount + " | " +
                dto.loanType + " | " +
                dto.bankName
            );
        }
    }
}

