import {
  ApplicationConfig,
  provideBrowserGlobalErrorListeners,
} from '@angular/core';

// Recursos de renderização e hidratação do Angular.
import {
  provideClientHydration,
  withEventReplay,
} from '@angular/platform-browser';

// Permite realizar requisições HTTP para o Spring Boot.
import { provideHttpClient, withFetch } from '@angular/common/http';

// Configuração principal da aplicação Angular.
export const appConfig: ApplicationConfig = {
  providers: [
    // Configura o tratamento global de erros.
    provideBrowserGlobalErrorListeners(),

    // Mantém a hidratação para o projeto com SSR.
    provideClientHydration(withEventReplay()),

    // Habilita a comunicação HTTP com o Spring Boot.
    provideHttpClient(withFetch()),
  ],
};
