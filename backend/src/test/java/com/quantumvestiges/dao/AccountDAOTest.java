package com.quantumvestiges.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mock;
import org.mockito.InjectMocks;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;

import com.quantumvestiges.dao.dto.OrderDAODTO;
import com.quantumvestiges.dao.dto.PurchasedItemDAODTO;
import com.quantumvestiges.dao.mapper.AccountDAOMapper;
import com.quantumvestiges.shared.TestConstants;

@ExtendWith(MockitoExtension.class)
class AccountDAOTest {
    @Mock
    private AccountDAOMapper mapper;
    @InjectMocks
    private AccountDAO dao;

    @BeforeEach
    public void setup() {
    }

    @Test
    public void getOrCreateOrder_NoOrderSuccess() {
        final OrderDAODTO order = OrderDAODTO.builder().items(null).build();
        when(mapper.getOrder(TestConstants.USER_1)).thenReturn(null, order);

        final OrderDAODTO result = dao.getOrCreateOrder(TestConstants.USER_1);
        verify(mapper).createOrder(TestConstants.USER_1);
        verify(mapper, times(2)).getOrder(TestConstants.USER_1);
        assertEquals(order, result);
        assertNotNull(result.getItems());
        assertEquals(List.of(), result.getItems());
    }

    @Test
    public void getOrCreateOrder_ExistingOrderSuccess() {
        final OrderDAODTO order = OrderDAODTO.builder().items(TestConstants.EXISTING_ORDER_DAO_LIST).build();
        when(mapper.getOrder(TestConstants.USER_1)).thenReturn(order);

        final OrderDAODTO result = dao.getOrCreateOrder(TestConstants.USER_1);

        verify(mapper, times(0)).createOrder(TestConstants.USER_1);
        verify(mapper).getOrder(TestConstants.USER_1);
        assertEquals(order, result);
        assertNotNull(result.getItems());
        assertEquals(TestConstants.EXISTING_ORDER_DAO_LIST, result.getItems());
    }

    @Test
    public void getOrCreateOrder_GetOrderFailed() {
        when(mapper.getOrder(TestConstants.USER_1)).thenThrow(RuntimeException.class);
        assertThrows(RuntimeException.class, () -> {
            dao.getOrCreateOrder(TestConstants.USER_1);
            verify(mapper, times(0)).createOrder(TestConstants.USER_1);
            verify(mapper, times(0)).getOrder(TestConstants.USER_1);
        });
    }

    @Test
    public void getOrCreateOrder_CreateOrderFailed() {
        when(mapper.getOrder(TestConstants.USER_1)).thenReturn(null);
        doThrow(RuntimeException.class).when(mapper).createOrder(TestConstants.USER_1);
        assertThrows(RuntimeException.class, () -> {
            dao.getOrCreateOrder(TestConstants.USER_1);
            verify(mapper, times(0)).createOrder(TestConstants.USER_1);
            verify(mapper).getOrder(TestConstants.USER_1);
        });
    }

    @Test
    public void getOrCreateOrder_NPE() {
        assertThrows(NullPointerException.class, () -> {
            dao.getOrCreateOrder(null);
            verify(mapper, times(0)).createOrder(TestConstants.USER_1);
            verify(mapper, times(0)).getOrder(TestConstants.USER_1);
        });
    }

    @Test
    public void insertItem_Success() {
        doNothing().when(mapper).insertItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
        dao.insertItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
        verify(mapper).insertItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
    }

    @Test
    public void insertItem_Failed() {
        doThrow(RuntimeException.class).when(mapper).insertItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
        assertThrows(RuntimeException.class, () -> {
            dao.insertItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
            verify(mapper, times(0)).insertItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
        });
    }

    @Test
    public void insertItem_NPE() {
        assertThrows(NullPointerException.class, () -> {
            dao.insertItem(null);
            verify(mapper, times(0)).insertItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
        });
    }

    @Test
    public void removeItem_Success() {
        doNothing().when(mapper).removeItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
        dao.removeItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
        verify(mapper).removeItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
    }

    @Test
    public void removeItem_Failed() {
        doThrow(RuntimeException.class).when(mapper).removeItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
        assertThrows(RuntimeException.class, () -> {
            dao.removeItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
            verify(mapper, times(0)).removeItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
        });
    }

    @Test
    public void removeItem_NPE() {
        assertThrows(NullPointerException.class, () -> {
            dao.removeItem(null);
            verify(mapper, times(0)).removeItem(TestConstants.EXISTING_ORDER_DAO_LIST.get(0));
        });
    }

    @Test
    public void closeOrder_Success() {
        doNothing().when(mapper).closeOrder(1, "COMPLETED");
        dao.closeOrder(1, "COMPLETED");
        verify(mapper).closeOrder(1, "COMPLETED");
    }

    @Test
    public void closeOrder_Failed() {
        doThrow(RuntimeException.class).when(mapper).closeOrder(1, "COMPLETED");
        assertThrows(RuntimeException.class, () -> {
            dao.closeOrder(1, "COMPLETED");
            verify(mapper).closeOrder(1, "COMPLETED");
        });
    }

    @Test
    public void closeOrder_NPE() {
        assertThrows(NullPointerException.class, () -> {
            dao.closeOrder(1, null);
            verify(mapper, times(0)).closeOrder(1, "COMPLETED");
        });
    }

    @Test
    public void addItemsToAccount_Success() {
        doNothing().when(mapper).addItemsToAccount(any(), any());
        dao.addItemsToAccount(List.of(), TestConstants.USER_1);
        verify(mapper).addItemsToAccount(List.of(), TestConstants.USER_1);
    }

    @Test
    public void addItemsToAccount_Failed() {
        doThrow(RuntimeException.class).when(mapper).addItemsToAccount(any(), any());
        assertThrows(RuntimeException.class, () -> {
            dao.addItemsToAccount(List.of(), TestConstants.USER_1);
            verify(mapper).addItemsToAccount(any(), any());
        });
    }

    @Test
    public void addItemsToAccount_NPE() {
        assertThrows(NullPointerException.class, () -> {
            dao.addItemsToAccount(null, null);
            verify(mapper, times(0)).addItemsToAccount(any(), any());
        });
        assertThrows(NullPointerException.class, () -> {
            dao.addItemsToAccount(List.of(), null);
            verify(mapper, times(0)).addItemsToAccount(any(), any());
        });
    }

    @Test
    public void getPurchasedItems_Success() {
        final List<PurchasedItemDAODTO> expectedOutput = TestConstants.generateListOfPurchasedItemDAODTO(TestConstants.USER_1, 3, 0);
        when(mapper.getPurchasedItems(any())).thenReturn(expectedOutput);
        final List<PurchasedItemDAODTO> output = dao.getPurchasedItems(TestConstants.USER_1);
        assertEquals(expectedOutput, output);
        verify(mapper).getPurchasedItems(TestConstants.USER_1);
    }

    @Test
    public void getPurchasedItems_Failed() {
        doThrow(RuntimeException.class).when(mapper).getPurchasedItems(any());
        assertThrows(RuntimeException.class, () -> {
            dao.getPurchasedItems(TestConstants.USER_1);
            verify(mapper).getPurchasedItems(any());
        });
    }

    @Test
    public void getPurchasedItems_NPE() {
        assertThrows(NullPointerException.class, () -> {
            dao.getPurchasedItems(null);
            verify(mapper, times(0)).getPurchasedItems(any());
        });
    }

    @Test
    public void getOrderHistory_Success() {
        when(mapper.getOrderHistory(any())).thenReturn(List.of(TestConstants.ORDER_DAO_DTO));
        final List<OrderDAODTO> output = dao.getOrderHistory(TestConstants.USER_1);
        assertEquals(List.of(TestConstants.ORDER_DAO_DTO), output);
    }

    @Test
    public void getOrderHistory_Failed() {
        doThrow(RuntimeException.class).when(mapper).getOrderHistory(any());
        assertThrows(RuntimeException.class, () -> {
            dao.getOrderHistory(TestConstants.USER_1);
            verify(mapper).getOrderHistory(any());
        });
    }

    @Test
    public void getOrderHistory_NPE() {
        assertThrows(NullPointerException.class, () -> {
            dao.getOrderHistory(null);
            verify(mapper, times(0)).getOrderHistory(any());
        });
    }

}
