# Sistemagas — Angular 22

Nova interface front-end do estudo de caso `sistemagas`, criada com Angular CLI 22.2.5 (standalone, CSS, SSR preservado, sem roteamento). O front-end Thymeleaf original permanece no projeto Spring Boot na porta 8080.

## Executar

Requer Node `>=22.22.3`, `>=24.15.0` ou `>=26.0.0`.

```powershell
npm install
npm start
```

`npm start` já usa `--host 127.0.0.1 --port 4200 --proxy-config proxy.conf.json`.

Se o Node instalado for 24.14.0:

```powershell
npx.cmd --yes -p node@24.15.0 -p @angular/cli@22.2.5 ng serve --host 127.0.0.1 --port 4200 --proxy-config proxy.conf.json
```

Acesse `http://127.0.0.1:4200` com o Spring Boot rodando na 8080.

## Estrutura

- `src/app/models` — interfaces e valores iniciais dos formulários.
- `src/app/services` — serviços `@Injectable` com GET/POST/PUT/DELETE via `HttpClient`.
- `src/app/clientes`, `src/app/botijoes`, `src/app/pedidos` — componentes com listagem, filtro, cadastro, edição e exclusão.
- `proxy.conf.json` — encaminha `/api` para `http://127.0.0.1:8080`.
- `src/app/app.config.ts` — registra `provideHttpClient(withFetch())`.

## Testes e build

```powershell
ng build
ng test --watch=false
```
