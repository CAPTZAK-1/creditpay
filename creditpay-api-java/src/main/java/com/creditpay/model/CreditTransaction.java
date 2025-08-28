Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditTransaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TransactionType type;
    private BigDecimal amount;
    private String note;
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    private CreditAccount account;
}
