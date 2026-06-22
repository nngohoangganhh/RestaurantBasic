package com.example.restaurant.service.impl;

import com.example.restaurant.dto.menu.MenuRequest;
import com.example.restaurant.dto.menu.MenuResponse;
import com.example.restaurant.entity.Menu;
import com.example.restaurant.exception.ResourceAlreadyExistsException;
import com.example.restaurant.exception.ResourceNotFoundException;
import com.example.restaurant.mapper.MenuMapper;
import com.example.restaurant.repository.MenuRepository;
import com.example.restaurant.service.MenuService;

import lombok.AllArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class MenuServiceImpl implements MenuService {
  

    private final MenuRepository menuRepository;
    private final MenuMapper menuMapper;

    //tất cả menu
    @Override
    public List<MenuResponse> getMenu() {
        return menuRepository.findAll()
                .stream()
                .map(menuMapper::toResponse)
                .toList();
    }
    //tạo menu
    @Override
    public MenuResponse createMenu(MenuRequest request) {
        if (menuRepository.existsByName(request.getName()))
            throw new ResourceAlreadyExistsException(request.getName());
        Menu menu = new Menu();
        menu.setName(request.getName());
        menu.setPrice(request.getPrice());
        menu.setDescription(request.getDescription());
        menu.setAvailable(request.isAvailable());
        Menu menuSaved = menuRepository.save(menu);

        return menuMapper.toResponse(menuSaved);
    }
    // cập nhật
    @Override
    public MenuResponse updateMenu(MenuRequest request, UUID id) {
        Menu menu =
                menuRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(id));

        if (menuRepository.existsByNameAndIdNot(request.getName(), id)) {
            throw new ResourceAlreadyExistsException("Tên menu đã tồn tại");
        }
        menu.setName(request.getName());
        menu.setDescription(request.getDescription());
        menu.setPrice(request.getPrice());
        menu.setUpdateAt(LocalDateTime.now());
        Menu saved = menuRepository.save(menu);
        return menuMapper.toResponse(saved);
    }
    // xóa menu
    @Override
    public void deleteMenu(UUID id) {
        if (!menuRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Không tìm thấy menu");
        }
        menuRepository.deleteById(id);
    }
}
