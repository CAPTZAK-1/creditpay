@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditAccount {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal balance = BigDecimal.ZERO;
    private String status = "active";
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    private Customer customer;
    @ManyToOne
    private Store store;

    @OneToMany(mappedBy = "account")
    private List<CreditTransaction> transactions = new ArrayList<>();
}
