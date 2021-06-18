package es.gossan.telefonia.mm.reseller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@EnableWebSecurity
@Configuration
public class ResellerSecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.csrf().disable().authorizeRequests()
                // .antMatchers("/**").permitAll();

                // resources
                // https://devel.gossan.es:8443/webjars/jquery/3.0.0/jquery.min.js
                .antMatchers("/webjars/bootstrap/**").permitAll().antMatchers("/webjars/jquery/**").permitAll().antMatchers("/webjars/popper.js/**")
                .permitAll().antMatchers("/webjars/font-awesome/**").permitAll().antMatchers("/css/**").permitAll().antMatchers("/js/**").permitAll()

                .antMatchers("/img/logo.gif").permitAll()
                // error pages
                .antMatchers("/403").permitAll().antMatchers("/401").permitAll().antMatchers("/error").permitAll()

                // version page
                .antMatchers("/version").permitAll()

                // # APP ############################

                // admin
                .antMatchers("/cdr/run").hasAuthority("ADMIN")

                .antMatchers("/user/**").hasAuthority("ADMIN")

                .antMatchers("/domain/**").hasAuthority("ADMIN")

                // user
                .anyRequest().authenticated()

                .and().formLogin().loginPage("/login").permitAll().and().logout().permitAll().and()

                .exceptionHandling().accessDeniedPage("/403");

    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

}