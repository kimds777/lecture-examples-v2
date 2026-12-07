package com.growmighty.lectures.firstday.tangledmonolith.cart;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "carts")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    @Column(nullable = false)
    private Long userId;

    private Cart (Long userId){
        validationUserId(userId);
        this.userId = userId;
    }

    public static Cart create(Long userId) {
        return new Cart(userId);
    }

    public void addItem(Long productId, int quantity) {

        CartItem existItem = findItem(productId);

        if(existItem != null){
            //같은 상품을 다시 담으면 수량 합산
            existItem.addQuantity(quantity);
        }else{
            CartItem item = CartItem.create(productId, quantity);
            item.assignCart(this);
            this.items.add(item);
        }

    }

    public void changeQuantity(Long productId, int quantity) {

        CartItem item = findItem(productId);

        if(item != null){
            item.changeQuantity(quantity);
        }else{
            //없는 상품의 수량 변경 · 삭제는 예외
            throw new IllegalArgumentException("존재하지 않는 상품입니다.");
        }
    }

    public void removeItem(Long productId) {

        CartItem item = findItem(productId);

        if(!items.remove(item)){
            //없는 상품의 수량 변경 · 삭제는 예외
            throw new NullPointerException("존재하지 않는 상품입니다.");
        }
    }

    private void validationUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("유저 아이디가 비어있을 수 없습니다.");
        }else if(userId < 0){
            throw new IllegalArgumentException("유효하지 않은 유저 아이디입니다.");
        }
    }


    public void clear() {
        this.items.clear();
    }

    private CartItem findItem(Long productId) {
        return items.stream().filter(itm -> itm.getProductId().equals(productId))
                .findFirst().orElse(null);
    }
}
