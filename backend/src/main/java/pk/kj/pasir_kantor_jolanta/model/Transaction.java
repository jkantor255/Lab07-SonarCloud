
package pk.kj.pasir_kantor_jolanta.model;
import pk.kj.passir_kantor_jolanta.model.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok. NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table (name = "transactions")

@SuppressWarnings("JpaDataSourceORMInspection")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    ///Lab03
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    ///

    private String tags;

    private String notes;

    private LocalDateTime timestamp;


    // Zadanie samodzielne:
//Zdefiniować wszystkie wymagane gettery i settery (w przypadku ID tylko getter), a także
//konstruktory z parametrami (wszystkie parametry poza ID), oraz bezparametrowy

//    public Long getId() {
//        return id;
//    }

//    public Double getAmount() {
//        return amount;
//    }
//
//    public void setAmount(Double amount) {
//        this.amount = amount;
//    }
//
//    public TransactionType getType() {
//        return type;
//    }
//
//    public void setType(TransactionType type) {
//        this.type = type;
//    }
//
//    public String getTags() {
//        return tags;
//    }
//
//    public void setTags(String tags) {
//        this.tags = tags;
//    }
//
//    public String getNotes() {
//        return notes;
//    }
//
//    public void setNotes(String notes) {
//        this.notes = notes;
//    }

//    public LocalDateTime getTimestamp() {
//        return timestamp;
//    }
//
//    public void setTimestamp(LocalDateTime timestamp) {
//        this.timestamp = timestamp;
//    }


//    public Transaction() {
//        this.timestamp = LocalDateTime.now();
//    }


//    public Transaction(Double amount, TransactionType type, String tags, String notes) {
//        this.amount = amount;
//        this.type = type;
//        this.tags = tags;
//        this.notes = notes;
//        this.timestamp = LocalDateTime.now();
//    }
}