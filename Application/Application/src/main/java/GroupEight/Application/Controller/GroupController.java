/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GroupEight.Application.Controller;

import GroupEight.Application.Service.GroupService;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author ADMIN
 */
@RestController
public class GroupController {

    private final GroupService groupService;

    @Autowired 
    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @GetMapping("/group")
    public Map<String, Object> getGroup() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("groupNumber", groupService.getGroupNumber());
        response.put("members", groupService.getMembers());
        return response;
}
}

