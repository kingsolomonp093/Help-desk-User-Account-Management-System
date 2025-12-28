// package com.examly.springapp.model;

// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;

// @Entity
// public class Role {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;
    
//     private String roleName;

//     public Role(){}

    

//     public Long getId(){
//         return id;
//     }

//     public String getName(){
//         return roleName;
//     }

//     public void setId(Long id){
//         this.id = id;
//     }

//     public void setRoleName(String roleName){
//         this.roleName = roleName;
//     }



//     public String getRoleName() {
//         // TODO Auto-generated method stub
//         throw new UnsupportedOperationException("Unimplemented method 'getRoleName'");
//     }

    
// }

package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roleName;

    public Role() {}

    public Long getId() {
        return id;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}
