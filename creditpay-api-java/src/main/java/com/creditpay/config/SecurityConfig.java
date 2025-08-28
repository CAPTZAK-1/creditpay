@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/health").permitAll()
                .requestMatchers(HttpMethod.GET, "/customers/**").hasAuthority("SCOPE_customers:read")
                .requestMatchers(HttpMethod.POST, "/customers/**").hasAuthority("SCOPE_customers:write")
                .requestMatchers(HttpMethod.GET, "/stores/**").hasAuthority("SCOPE_stores:read")
                .requestMatchers(HttpMethod.POST, "/stores/**").hasAuthority("SCOPE_stores:write")
                .requestMatchers(HttpMethod.GET, "/accounts/**").hasAuthority("SCOPE_accounts:read")
                .requestMatchers(HttpMethod.POST, "/accounts/**").hasAuthority("SCOPE_accounts:write")
                .requestMatchers(HttpMethod.POST, "/accounts/*/transactions").hasAuthority("SCOPE_transactions:write")
                .anyRequest().authenticated()
            )
            .oauth2ResourceServer(oauth2 -> oauth2.jwt());
        return http.build();
    }
}