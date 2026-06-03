package com.fundasoftai.service;

import com.fundasoftai.dto.TestRequest;
import com.fundasoftai.dto.TestResponse;
import com.fundasoftai.model.Test;

import java.util.List;

public interface TestService {

    TestResponse crearTest(TestRequest request);

    List<TestResponse> listarTest();

    List<TestResponse> listarTestActivos();

    Test buscarEntidadPorId(String id);

    TestResponse editarTest(String id, TestRequest request);

    void desactivarTest(String id);
}
