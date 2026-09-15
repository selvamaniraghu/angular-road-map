Fullstack developer questions

	=> Angular + Spring Boot integration

		- Angular (frontend) communicates with Spring Boot (backend) using REST APIs over HTTP to build full-stack applications.

		- The backend processes the request and returns JSON responses, which Angular uses to update the UI.

		Simple Architecture:

			👉 Angular → sends HTTP request
			👉 Spring Boot → processes request
			👉 Returns JSON response
			👉 Angular → displays data

		Flow:

			- User interacts with Angular UI
			- Angular calls API using HttpClient
			- Spring Boot handles request (Controller → Service → Repository)
			- Returns JSON response
			- Angular updates UI

		Angular Side Example:

			this.http.get('http://localhost:8080/api/users')
			  .subscribe(res => {
			    this.users = res;
			  });

		Spring Boot Side Example:

			@RestController
			@RequestMapping("/api")
			public class UserController {

			  @GetMapping("/users")
			  public List<User> getUsers() {
			    return userService.getAllUsers();
			  }
			}

		Authentication (JWT Flow):

			1. User logs in (Angular)
			2. Spring Boot returns JWT token
			3. Angular stores token
			4. Sends token in headers (Interceptor)
			5. Backend validates token

		CORS Configuration (Important):

			@CrossOrigin(origins = "http://localhost:4200")

			- Allows Angular to access backend

		Key Points to Mention:

			- REST API communication
			- JSON data exchange
			- HttpClient in Angular
			- Controllers in Spring Boot
			- JWT authentication
			- CORS handling

		How to secure APIs?

			- Using JWT authentication.

		How to handle errors?

			Angular → catchError
			Backend → exception handling

		How to optimize performance?

			- How to optimize performance?

	=> JWT authentication

		- JWT (JSON Web Token) authentication is a method where a token is used to securely transmit user identity between client and server.

		- JWT authentication is a stateless authentication mechanism where the server generates a token after successful login, and the client sends this token in every request for authentication. The server validates the token instead of maintaining session data.

		- JWT = token-based authentication without sessions.

		Simple Idea:

			👉 User logs in
			👉 Server generates token
			👉 Client stores token
			👉 Sends token with every request
			👉 Server validates token

		JWT Structure:

			A JWT has 3 parts:

				Header.Payload.Signature

					Header → algorithm info
					Payload → user data
					Signature → security validation

		Flow (Angular + Backend):

			- User enters login credentials
			- Backend (e.g., Spring Boot) validates user
			- Backend returns JWT token
			- Angular stores token (localStorage/sessionStorage)
			- Angular sends token in every request
			- Backend verifies token and responds

		Angular Example (Interceptor)

			const token = localStorage.getItem('token');

			const reqClone = req.clone({
			  setHeaders: {
			    Authorization: `Bearer ${token}`
			  }
			});

		Backend Example (Concept):

			// Validate JWT token before processing request

		Key Benefits:

			- Stateless (no session storage)
			- Scalable
			- Secure (signed token)

		Where to store JWT?

			- localStorage / sessionStorage (or cookies for better security)

		What if token expires?

			- Use refresh token or redirect to login

		Why called stateless?

			- Server does not store session data

	=> API error handling

		- API error handling is the process of capturing and managing errors from HTTP requests to ensure a smooth user experience.

		- API error handling in Angular is done using RxJS operators like catchError to handle HTTP errors, along with interceptors for global error handling. 
		It helps manage errors, show user-friendly messages, and maintain application stability.

		- API error handling = catching and managing HTTP errors.

		Simple Idea:

			👉 API fails
			👉 Catch the error
			👉 Show message / handle logic

		Using catchError (Most Common)

			this.http.get('/api/users').pipe(
			  catchError(error => {
			    console.error('Error:', error);
			    return of([]); // fallback data
			  })
			).subscribe();

		Handling Different Error Types

			catchError(error => {
			  if (error.status === 404) {
			    console.log('Not Found');
			  } else if (error.status === 500) {
			    console.log('Server Error');
			  }
			  return throwError(() => error);
			})

		Global Error Handling (Interceptor)

			return next.handle(req).pipe(
			  catchError(err => {
			    if (err.status === 401) {
			      // redirect to login
			    }
			    return throwError(() => err);
			  })
			);

		Best Practices:

			- Show user-friendly messages
			- Log errors for debugging
			- Retry for temporary failures
			- Handle globally using interceptor

		Why use interceptor?

			- To handle errors globally.

		What is throwError?

			- Used to rethrow the error after handling.

		How to handle 401 errors?

			- Redirect user to login.

	=> Performance optimization

		- Performance optimization in Angular is the process of improving application speed, reducing load time, and minimizing unnecessary re-renders.

		- Angular performance optimization involves techniques like using OnPush change detection, trackBy in ngFor, lazy loading modules, AOT compilation, tree shaking, 
		and optimizing API calls using RxJS. These help reduce unnecessary rendering and improve application speed.

		- Optimize Angular by reducing re-renders and bundle size.

		Key Techniques:

			1. Change Detection Optimization

				- Use OnPush strategy

				@Component({
				  changeDetection: ChangeDetectionStrategy.OnPush
				})

				- Updates UI only when inputs change

			2. Use trackBy in *ngFor

				<div *ngFor="let item of items; trackBy: trackById"></div>

				- Prevents re-rendering entire list

			3. Lazy Loading Modules

				- Load modules only when needed

				loadChildren: () => import('./admin/admin.module')

			4. AOT Compilation

				- Compile code at build time for faster execution

			5. Tree Shaking

				- Remove unused code to reduce bundle size

			6. Use Async Pipe

				{{ data$ | async }}

				- Automatically subscribes/unsubscribes

			7. Optimize API Calls

				- Use debounceTime
				- Use switchMap
				- Avoid unnecessary calls

			8. Caching

				- Store API responses to reduce repeated calls

			9. Minimize DOM Manipulation

				- Avoid direct DOM access (use Angular bindings)

			10. Use Standalone Components

				- Reduce module overhead and improve load time

	Why OnPush improves performance?

		- It limits change detection cycles.

	Why trackBy is important?

		- Prevents full DOM re-render.

	Lazy loading vs eager loading?

		Lazy → load on demand
		Eager → load at start

				