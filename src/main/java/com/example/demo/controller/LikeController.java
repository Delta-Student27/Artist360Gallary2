// package com.example.demo.controller;

// import com.example.demo.dto.LikeDTO;
// import com.example.demo.service.LikeService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/api/likes")
// @CrossOrigin("*")
// public class LikeController {

//     @Autowired
//     private LikeService likeService;

//     // ✅ Like an artwork (private API)
//     @PostMapping
//     public String like(@RequestBody LikeDTO likeDTO) {
//         likeService.likeArtwork(likeDTO.getUserId(), likeDTO.getArtworkId());
//         return "Liked successfully";
//     }
// }


package com.example.demo.controller;

import com.example.demo.dto.LikeDTO;
import com.example.demo.model.User;
import com.example.demo.service.LikeService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/likes")
@CrossOrigin("*")
public class LikeController {

    @Autowired
    private LikeService likeService;

    @Autowired
    private UserService userService;

    /**
     * 🔹 Like an artwork
     * - Private API (JWT token required)
     * - User is determined from JWT token
     */
    @PostMapping
    public String like(@RequestBody LikeDTO likeDTO) {

        // ✅ Get email from JWT token
        String email = (String) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();

        // ✅ Fetch User from DB using email
        User user = userService.getUserByEmail(email);

        // ✅ Call service
        likeService.likeArtwork(user.getId(), likeDTO.getArtworkId());

        return "Liked successfully";
    }
}