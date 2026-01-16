package com.example.schedule.Controller;

import com.example.schedule.DTO.ScheduleDTO;
import com.example.schedule.Service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ScheduleController {
    //사용할 클래스 생성(Service)
    private final ScheduleService scheduleService;

    //1. 전체조회
    //매핑명 : Get, /list
    //입력 : 없음
    //출력 : /schedule/list.html, List<ScheduleDTO>
    @GetMapping({"/", "/list"})
    public String listForm(Model model) {
        //서비스로 데이터를 조회
        List<ScheduleDTO> result = scheduleService.list();
        //조회한 내용을 저장
        model.addAttribute("scheduleDTO", result);
        return "schedule/list"; //페이지 이동
    }
    //2. 개별조회
    //매핑명 : Get, /detail
    //입력 : 조회할 id
    //출력 : /schedule/detail.html, ScheduleDTO
    @GetMapping("/detail")
    public String readForm(Long id, Model model) {
        //서비스로 해당 데이터를 조회
        ScheduleDTO result = scheduleService.read(id);
        //조횐한 내용을 저장
        model.addAttribute("scheduleDTO", result);
        return "schedule/detail"; //페이지 이동
    }
    //3. 삽입
    //맵핑명 : Get, /add
    //입력 : 없음
    //출력 : /schedule/add.html, 없음(검증처리시 DTO전달)
    @GetMapping("/add")
    public String addForm(){
        return "/schedule/add"; //페이지 이동
    }
    //맵핑명 : Post, /add
    //입력 : 작성한 ScheduleDTO
    //출력 : /list요청,  없음
    @PostMapping("/add")
    public String addProc(ScheduleDTO scheduleDTO) {
        //서비스를 이용해서 저장처리
        scheduleService.save(scheduleDTO);
        return "redirect:/list"; //list요청
    }
    //4. 수정
    //맵핑명 : get, /edit
    //입력 : 수정할 대상의 id
    //출력 : /schedule/edit.html, 수정할 ScheduleDTO
    @GetMapping("/edit")
    public String editForm(Long id, Model model) {
        //서비스에서 데이터를 조회
        ScheduleDTO result = scheduleService.read(id);
        //저장
        model.addAttribute("scheduleDTO", result);
        return "schedule/edit"; //페이지 이동
    }
    //맵핑명 : post, /edit
    //입력 : 수정할 ScheduleDTO
    //출력 : /list요청, 없음
    @PostMapping("/edit")
    public String editProc(ScheduleDTO scheduleDTO) {
        //서비스에 수정된 내용을 저장
        scheduleService.update(scheduleDTO);
        return "redirect:/list"; //요청
    }

    //5. 삭제
    //맵핑 : get, /delete
    //입력 : 삭제할 대상 id
    //출력 : /list요청, 없음
    @GetMapping("/delete")
    public String deleteForm(Long id) {
        //서비스를 이용해서 삭제처리
        scheduleService.delete(id);
        return "redirect:/list"; //요청
    }
}
