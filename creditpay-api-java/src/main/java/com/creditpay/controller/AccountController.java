@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountRepository accountRepo;
    private final CustomerRepository customerRepo;
    private final StoreRepository storeRepo;
    private final TransactionRepository txRepo;

    @PostMapping
    public CreditAccount create(@RequestBody Map<String, Long> payload) {
        var customer = customerRepo.findById(payload.get("customerId")).orElseThrow();
        var store = storeRepo.findById(payload.get("storeId")).orElseThrow();
        var acc = new CreditAccount();
        acc.setCustomer(customer);
        acc.setStore(store);
        return accountRepo.save(acc);
    }

    @GetMapping("/{id}")
    public CreditAccount get(@PathVariable Long id) {
        return accountRepo.findById(id).orElseThrow();
    }

    @PostMapping("/{id}/transactions")
    @Transactional
    public CreditTransaction addTransaction(@PathVariable Long id, @RequestBody CreditTransaction t) {
        var acc = accountRepo.findById(id).orElseThrow();
        t.setAccount(acc);
        var saved = txRepo.save(t);
        if (t.getType() == TransactionType.DEBIT) {
            acc.setBalance(acc.getBalance().add(t.getAmount()));
        } else {
            acc.setBalance(acc.getBalance().subtract(t.getAmount()));
        }
        accountRepo.save(acc);
        return saved;
    }
}