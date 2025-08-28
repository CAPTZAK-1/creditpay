@RestController
@RequestMapping("/stores")
@RequiredArgsConstructor
public class StoreController {
    private final StoreRepository repo;

    @GetMapping
    public List<Store> all() { return repo.findAll(); }

    @PostMapping
    public Store create(@RequestBody Store s) {
        return repo.save(s);
    }
}