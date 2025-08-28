@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerRepository repo;

    @GetMapping
    public List<Customer> all() { return repo.findAll(); }

    @PostMapping
    public Customer create(@RequestBody Customer c) {
        return repo.save(c);
    }
}