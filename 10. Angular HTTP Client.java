Angular HTTP Client

	=> HTTP Interceptors in Angular

		- HTTP Interceptors are used to intercept and modify HTTP requests and responses globally before they are handled by the application.

		- They are commonly used for adding authentication tokens, handling errors, and logging API calls.

		=> Simple Idea

			👉 Every API request/response passes through interceptor
			👉 You can:

				- Add headers (like JWT token)
				- Handle errors
				- Log requests

		=> Example (Add JWT Token)

			@Injectable()
			export class AuthInterceptor implements HttpInterceptor {

			  intercept(req: HttpRequest<any>, next: HttpHandler) {
			    const token = localStorage.getItem('token');

			    const cloned = req.clone({
			      setHeaders: {
			        Authorization: `Bearer ${token}`
			      }
			    });

			    return next.handle(cloned);
			  }
			}

		=> Register Interceptor

			providers: [
			  { provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor, multi: true }
			]

		=> Common Use Cases

			🔐 Add authentication token
			❌ Global error handling (401, 500)
			📊 Logging requests
			🔁 Retry failed requests

		=> Quick Flow

			👉 Request → Interceptor → Server
			👉 Response → Interceptor → Component

		=> ⚠️ Common Follow-Up Questions

			1. Why use req.clone()?

				- Because HTTP requests are immutable.

			2. Can we have multiple interceptors?

				- Yes, they execute in order.

			3. How to handle errors globally?

				- Using catchError inside interceptor.

	=> Angular Error Handling

		- Error handling in Angular is the process of detecting, managing, and responding to errors in an application, especially during API calls and runtime.

		- Angular error handling is used to manage errors at different levels such as HTTP errors using catchError, 
		global errors using ErrorHandler, and interceptor-based error handling for API calls. It helps improve user experience and application stability.

		=> Types of Error Handling

			1. HTTP Error Handling (Most Common)

				Example:

					this.http.get('/api/users').pipe(
					  catchError(error => {
					    console.error(error);
					    return of([]);
					  })
					).subscribe();

					- Uses RxJS catchError

			2. Global Error Handling

				- Handle all application errors in one place

				Example:

					@Injectable()
					export class GlobalErrorHandler implements ErrorHandler {
					  handleError(error: any) {
					    console.error('Global Error:', error);
					  }
					}

				Register:

					{ provide: ErrorHandler, useClass: GlobalErrorHandler }

			3. HTTP Interceptor Error Handling

				return next.handle(req).pipe(
				  catchError(err => {
				    if (err.status === 401) {
				      // handle unauthorized
				    }
				    return throwError(() => err);
				  })
				);

			=> Common Use Cases

				- Show user-friendly messages
				- Handle API failures
				- Redirect on 401 (unauthorized)
				- Log errors

			=> Quick Flow

				👉 Error occurs
				👉 Catch using catchError / interceptor / global handler
				👉 Handle or log error

			=> Common Follow-Up Questions

				1. Why use catchError?

					- To handle API errors in RxJS streams.

				2. Difference between interceptor and global error handler?

					- Interceptor → HTTP errors
					- Global handler → all runtime errors

				3. What is throwError?

					- Used to rethrow error after handling

	=> Retry in Angular (RxJS)

		- Retry is an RxJS operator used to automatically re-execute a failed observable (like an API call) a specified number of times.

		=> Simple Idea

			👉 API fails
			👉 Instead of failing immediately
			👉 Retry tries again automatically

		=> Example

			this.http.get('/api/data').pipe(
			  retry(3)
			).subscribe();

			- If request fails → it retries 3 times

		=> When to Use

			- Temporary network issues
			- Server timeouts
			- Unstable APIs

		=> Important Behavior

			- Retries only on error
			- Stops after max attempts
			- If still fails → throws error

		=> Retry with Delay (Advanced)

			this.http.get('/api').pipe(
			  retryWhen(errors =>
			    errors.pipe(delay(1000), take(3))
			  )
			).subscribe();

			- Retry 3 times with 1-second delay

		=> Quick One-Liner

			- Retry = automatically try API again on failure.

		=> Common Follow-Up Questions

			1. Difference between retry and retryWhen

				retry → fixed retry count
				retryWhen → custom retry logic (delay, conditions)

			2. When not to use retry?

				- For client errors (like 400, 401)

	=> Token injection

		- Token injection is the process of automatically attaching an authentication token (like JWT) to every HTTP request sent from the Angular application.

		- This ensures secure communication with backend APIs without manually adding tokens to each request.

		- Token injection = automatically adding JWT to API requests.

		=> Why It’s Needed

			- Secure APIs require authentication
			- Avoid manually adding token in every request
			- Centralized and clean approach

		=> How It Works (Using Interceptor)

			@Injectable()
			export class AuthInterceptor implements HttpInterceptor {

			  intercept(req: HttpRequest<any>, next: HttpHandler) {
			    const token = localStorage.getItem('token');

			    const clonedReq = req.clone({
			      setHeaders: {
			        Authorization: `Bearer ${token}`
			      }
			    });

			    return next.handle(clonedReq);
			  }
			}

		=> Registration

			providers: [
			  { provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor, multi: true }
			]

		=> Flow

			👉 Request sent
			👉 Interceptor adds token
			👉 Server validates token
			👉 Response returned

		=> Common Follow-Up Questions

			1. Why use interceptor for token injection?

				- To handle all requests globally in one place.

			2. Where is token stored?

				- Usually in localStorage or sessionStorage (or more securely in cookies).

			3. What if token is expired?

				- Handle in interceptor (refresh token / redirect to login).
