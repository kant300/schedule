package com.example.schedule.Service;

import com.example.schedule.DTO.ScheduleDTO;
import com.example.schedule.Entity.ScheduleEntity;
import com.example.schedule.Repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    //필요한 클래스 생성(Repository, ModelMapper, Util)
    private final ScheduleRepository scheduleRepository; //데이터베이스 처리
    private final ModelMapper modelMapper; //변환

    //1. 전체조회(검색, 페이지)
    //입력 : 없음
    //출력 : List<ScheduleDTO>
    public List<ScheduleDTO> list() {
        //데이터베이스에서 조회
        List<ScheduleEntity> search = scheduleRepository.findAll();
        //Entity->DTO변환
        List<ScheduleDTO> result = Arrays.asList(
                modelMapper.map(search, ScheduleDTO[].class));
        //전달
        return result;
    }

    //2. 개별조회
    //입력 : 조회할 기본키(id)
    //출력 : ScheduleDTO
    public ScheduleDTO read(Long id) {
        //해당데이터 조회
        Optional<ScheduleEntity> read = scheduleRepository.findById(id);
        //Entity->DTO변환
        ScheduleDTO result = modelMapper.map(read, ScheduleDTO.class);
        //전달
        return result;
    }
    //3. 삽입
    //입력 : 작성한 ScheduleDTO
    //출력 : 없음
    public void save(ScheduleDTO scheduleDTO) {
        //DTO->Entity
        ScheduleEntity scheduleEntity = modelMapper.map(scheduleDTO, ScheduleEntity.class);
        //저장
        scheduleRepository.save(scheduleEntity);
    }
    //4. 수정
    //입력 : 수정한 ScheduleDTO
    //출력 : 없음
    public void update(ScheduleDTO scheduleDTO) {
        //DTO->Entity
        ScheduleEntity scheduleEntity = modelMapper.map(scheduleDTO, ScheduleEntity.class);
        //수정할 데이터를 조회
        Optional<ScheduleEntity> read = scheduleRepository.findById(scheduleDTO.getId());
        //데이터 존재여부 판별
        if(read.isPresent()) { //수정할 데이터가 존재하면
            scheduleRepository.save(scheduleEntity); //수정한 내용을 저장
        }
    }
    //5. 삭제
    //입력 : 삭제할 대상 id(기본키)
    //출력 : 없음
    public void delete(Long id) {
        scheduleRepository.deleteById(id); //삭제
    }
}
