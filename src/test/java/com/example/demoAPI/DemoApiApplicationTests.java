package com.example.demoAPI;

import com.example.demoAPI.entity.Property;
import com.example.demoAPI.repository.PropertyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnit;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.MockitoAnnotations.openMocks;

@ExtendWith(MockitoExtension.class)
class DemoApiApplicationTests {

	@Mock
	PropertyRepository propertyRepository;

	@Test
	void contextLoads() {
	}

	@BeforeEach
	void init(){
		openMocks(PropertyRepository.class);

	}

	@Test
	void testRepo(){
		Property expectedProperty=
				Property.builder()
						.age(2)
						.id(10)
						.location("Texas")
						.build();
		doReturn(expectedProperty).when(propertyRepository).findPropertyById(eq(10));

		Property property=propertyRepository.findPropertyById(10);

		assertEquals(expectedProperty, property);
	}


}
