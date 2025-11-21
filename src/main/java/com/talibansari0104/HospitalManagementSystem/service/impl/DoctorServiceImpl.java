package com.talibansari0104.HospitalManagementSystem.service.impl;
import com.talibansari0104.HospitalManagementSystem.dto.department.DepartmentWIthHod;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.AddDoctorDto;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.DoctorDto;
import com.talibansari0104.HospitalManagementSystem.dto.doctor.DoctorDtoWithDetail;
import com.talibansari0104.HospitalManagementSystem.entity.Department;
import com.talibansari0104.HospitalManagementSystem.entity.Doctor;
import com.talibansari0104.HospitalManagementSystem.repository.DoctorRepository;
import com.talibansari0104.HospitalManagementSystem.service.DoctorService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {
     private final DoctorRepository doctorRepository;
     private final ModelMapper modelMapper;


    @Override
    public DoctorDto addDoctor(AddDoctorDto addDoctorDto) {
        Doctor doctor = new Doctor();
        modelMapper.map(addDoctorDto, doctor);
        Doctor savedDoctor = doctorRepository.save(doctor);
        return modelMapper.map(savedDoctor, DoctorDto.class);

    }

    @Override
    public DoctorDto findDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("no doctor found by this id"));
        return modelMapper.map(doctor, DoctorDto.class);
    }

    @Override
    public List<DoctorDto> getAllDoctor() {
        List<Doctor> doctors = doctorRepository.findAll();
        return doctors.stream().map(doctor -> modelMapper.map(doctor, DoctorDto.class)).toList();
    }

    @Override
    public void DeleteDoctorById(Long id) {
        if (!doctorRepository.existsById(id)) throw new IllegalArgumentException("No doctor found with this id");
        doctorRepository.deleteById(id);
    }

    @Override
    public DoctorDto updateDoctorById(Long id, Map<String, Object> updates) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("doctor not found with this id"));
        updates.forEach((key, value)->{
            switch (key){
                case "name" : doctor.setName((String) value);
                break;
                case "email" : doctor.setEmail((String) value);
                break;
                case "specialization" : doctor.setSpecialization((String) value);
                break;
                default: throw new IllegalArgumentException("at-least a field required to updated the data");
            }
        });
        Doctor updatedDoctor = doctorRepository.save(doctor);
        return modelMapper.map(updatedDoctor, DoctorDto.class);
    }

    @Override
    @Transactional
    public DoctorDtoWithDetail findDoctorWithDetailById(Long id) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("no doctor found!!"));
        DoctorDtoWithDetail dd = new DoctorDtoWithDetail();
        modelMapper.map(doctor, dd);
        dd.setAppointments(doctor.getAppointments());
        dd.setDepartments(doctor.getDepartments());
        dd.setHeadOf(doctor.getHeadOf());
        return dd;
    }

    @Override
    @Transactional
    public Set<DepartmentWIthHod> getDepartmentsByDoctorId(Long id) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow();
        Set<Department> departments = doctor.getDepartments();
        return departments.stream().map(department -> modelMapper.map(department, DepartmentWIthHod.class)).collect(Collectors.toSet());
    }


}
