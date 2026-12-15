package se.skl.tp;

import org.apache.cxf.Bus;
import org.apache.cxf.bus.spring.SpringBusFactory;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.GenericApplicationContext;
import se.skl.tp.hsa.cache.HsaCacheImpl;
import se.skltp.takcache.TakCacheImpl;
import se.skltp.takcache.services.TakServiceImpl;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class SpringCompatibilityTest {

  @Test
  void cacheBeansAndCxfBusInitialize() {
    try (GenericApplicationContext context = new GenericApplicationContext()) {
      context.registerBean(HsaCacheImpl.class);
      context.registerBean(TakServiceImpl.class, () -> new TakServiceImpl("http://localhost:8882", "test"));
      context.registerBean(TakCacheImpl.class, () -> new TakCacheImpl(context.getBean(TakServiceImpl.class)));
      context.refresh();

      assertNotNull(context.getBean(HsaCacheImpl.class));
      assertNotNull(context.getBean(TakCacheImpl.class));

      Bus bus = new SpringBusFactory().createBus();
      try {
        assertNotNull(bus);
      } finally {
        bus.shutdown(true);
      }
    }
  }
}
