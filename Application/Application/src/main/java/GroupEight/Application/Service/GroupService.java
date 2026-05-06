/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GroupEight.Application.Service;

import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author ADMIN
 */
@Service
public class GroupService {

    public int getGroupNumber() {
        return 8; 
    }
    
    public List<String> getMembers() {
        return Arrays.asList("1. Anh", "2. Thao", "3. Dang", "4. Duong", "5. Oanh", "6. Nghia", "7. Thinh");
    }
}
