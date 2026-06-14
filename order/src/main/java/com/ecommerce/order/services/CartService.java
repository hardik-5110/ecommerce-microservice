package com.ecommerce.order.services;

import java.math.BigDecimal;
import java.util.List;
// import java.util.Optional;

// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.order.dto.CartItemRequest;
import com.ecommerce.order.models.CartItem;
import com.ecommerce.order.repository.CartItemRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {

    // private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    // private final UserRepository userRepository;
    
    public boolean addToCart(String userId, CartItemRequest cartItemRequest){
        // look for product
        // Optional<Product> productOpt = productRepository.findById(cartItemRequest.getProductId());
        // if(productOpt.isEmpty())
        //     return false;

        // Product product = productOpt.get();
        // if(product.getStockQuantity() < cartItemRequest.getQuantity()){
        //     return false;
        // }

        // Optional<Users> userOpt = userRepository.findById(Long.valueOf(userId));
        // if(userOpt.isEmpty())
        //     return false;
    
        // Users user = userOpt.get();

        CartItem existingCartItem = cartItemRepository.findByUserIdAndProductId(userId,cartItemRequest.getProductId());
        if(existingCartItem != null){
            // Update the quantity
            existingCartItem.setQauntity(existingCartItem.getQauntity()+cartItemRequest.getQuantity());
            existingCartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(existingCartItem);
        }else{
            // creatte new cart item
            CartItem cartItem = new CartItem();
            cartItem.setUserId(Long.valueOf(userId));
            cartItem.setProductId(cartItemRequest.getProductId());
            cartItem.setQauntity(cartItemRequest.getQuantity());
            cartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(cartItem);
        }
        return true;
    }

    public boolean deleteItemFromCart(String userId,String productId){
        // Optional<Product> productOpt = productRepository.findById(productId);        
        // Optional<Users> userOpt = userRepository.findById(Long.valueOf(userId));
        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(userId, productId);

        if(cartItem!=null){
            cartItemRepository.delete(cartItem);
            return true;
        }

        return false;
    }

    public List<CartItem> getCart(String userId){
        return cartItemRepository.findByUserId(userId);
        // return userRepository.findById(Long.valueOf(userId))
        // .map(cartItemRepository::findByUser)
        // .orElseGet(List::of);
    }

    public void clearCart(String userId){
        // userRepository.findById(Long.valueOf(userId)).ifPresent(
        //     cartItemRepository::deleteByUser
        // );
        cartItemRepository.deleteByUserId(userId);

    }
}
