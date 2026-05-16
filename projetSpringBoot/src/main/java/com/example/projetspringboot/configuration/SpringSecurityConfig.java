package com.example.projetspringboot.configuration;

import com.example.projetspringboot.service.UserDetailsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;


import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration // definit dans le context spring cette classe en tant que bean de configuration
@EnableWebSecurity // définit la classe SpringSecurityConfig en tant que configuration Spring Security
@EnableMethodSecurity(prePostEnabled = true)
public class SpringSecurityConfig {
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserDetailsServiceImpl userDetailsServiceImpl;
   // @Bean
    public JdbcUserDetailsManager jdbcUserDetailsManager(DataSource datasource){
        return new JdbcUserDetailsManager(datasource);
    }

    //@Bean
    public InMemoryUserDetailsManager inMemoryUserDetailsManager(){

        return new InMemoryUserDetailsManager(
               // User.withUsername("user1").password("{noop}1234").roles("user").build(),
                User.withUsername("user1").password(passwordEncoder.encode("1234")).roles("user").build(),
                User.withUsername("user2").password(passwordEncoder.encode("1234")).roles("user").build(),
                User.withUsername("user3").password(passwordEncoder.encode("1234")).roles("user","ADMIN").build()
        );
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
          //httpSecurity.formLogin();
        httpSecurity.formLogin().loginPage("/login").defaultSuccessUrl("/").permitAll();

     httpSecurity.authorizeHttpRequests().requestMatchers("/webjars/**", "style3.css", "https://unpkg.com/boxicons@2.0.7/css/boxicons.min.css").permitAll();


     // httpSecurity.authorizeHttpRequests().requestMatchers("/user/**").hasRole("USER");
       // httpSecurity.authorizeHttpRequests().requestMatchers("/admin/**").hasRole("ADMIN");
          httpSecurity.authorizeHttpRequests().anyRequest().authenticated();
          httpSecurity.exceptionHandling().accessDeniedPage("/Pas autorisé");
          httpSecurity.userDetailsService(userDetailsServiceImpl);
          return httpSecurity.build();
      }
    // Les authorisations :  Chaine de filtres de sécurité

    //  la méthode  configure() qui prend en paramètre un objet  HTTPSecurity pour faire passer toutes les requêtes HTTP à
    //  travers la chaîne de filtres de sécurité, et configurez le formulaire de connexion par défaut avec la méthode
    /*@Override
    protected void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests() // authorisation des requêttes
                .antMatchers("/admin").hasRole("ADMIN") // sur des ressources verouillées par le role ADMIN
                .antMatchers("/user").hasRole("USER") // sur des ressources verouillées par le role USER
                .anyRequest().authenticated() // et sur toute requêtte qui nécessite une authentification
                .and()
                .formLogin() // provenant du fomulaire de login
                .and()
                .oauth2Login();
    }

    // méthode  configure()  avec la classe AuthenticationManagerBuilder pour gérer la série de règles d’authentification.
    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.inMemoryAuthentication()
                .withUser("springuser").password(passwordEncoder().encode("spring123")).roles("USER") // springuser a le role USER
                .and()
                .withUser("springadmin").password(passwordEncoder().encode("admin123")).roles("USER","ADMIN"); // springadmin a le role USER et ADMIN
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
*/
}