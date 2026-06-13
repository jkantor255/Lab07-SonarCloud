package pk.kj.pasir_kantor_jolanta.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@AllArgsConstructor
public class BalanceDTO {
         double totalIncome;
         double totalExpense;
         double balance;
}
