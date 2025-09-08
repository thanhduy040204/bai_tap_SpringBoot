package com.cybersoft.demospringboot10.config;

import com.cybersoft.demospringboot10.entity.Role;
import com.cybersoft.demospringboot10.entity.User;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration //Khai bao day la file cau inh cho Spring quet o tang config
public class IOCConfig {

    @Value("${user.username}")
    private String username;

    @Value("${role.name}")
    private String roleName;

    //@Bean : Khai báo cho Spring biết đây là nơi khai báo các Bean (đối tượng) gán sẵn gtrị và đưa lên IOC container
    @Bean("nguyenvana")// Đặt tên cho Bean, nếu ko đặt tên thì Bean sẽ là tên hàm
    public User user(){
        System.out.println("Khoi tao Bean User");
        User user = new User();
        user.setId(1);
        user.setName(username);

        return user;
    }
// Lỗi Ambiguous: khi có nhiều bean lưu trên IOC nó sẽ không biết lấy cái nào nên phải dùng @Primary để biết lấy cái nào ưu tiên
    @Bean("tranvanc")
    @Primary //Khi có nhiều Bean cùng kiêểu dữ liệu, @Primary sẽ ưu tiên lấy Bean có @Primary
    public User user2(){
        System.out.println("Khoi tao Bean User2");
        User user = new User();
        user.setId(2);
        user.setName("Tran Van C");

        return user;
    }

    @Bean
    public Role role(@Qualifier("nguyenvana") User user,User user1){ //hàm có tham số, Spring sẽ tự động lấy Bean
        Role role = new Role();
        role.setId(1);
        role.setName(roleName);
        role.setUsername(user.getName());

        System.out.println("Khoi tao Bean Role " + user.getName() +" - " + user1.getName());
        return role;
    }


}

