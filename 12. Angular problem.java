Angular problem

	1. Search Filter with Debounce (RxJS)

		Problem: Create a search input that:

			- Calls API while typing
			- Avoids too many API calls

				searchControl = new FormControl();

				ngOnInit(): void {
				    this.searchControl.valueChanges
				      .pipe(
				        debounceTime(500),
				        distinctUntilChanged(),
				        filter(value => !!value && value.trim().length > 0),
				        switchMap(value =>
				          this.customerService.searchCustomers(value!.trim())
				        )
				      )
				      .subscribe(response => {
				        this.customers = response;
				    });
				}

			-> debounceTime(500) → wait until the user stops typing
			-> distinctUntilChanged() → don't call if the value hasn't changed
			-> switchMap() → cancel the previous API request when a new search starts
			-> filter() → ignore empty searches

	2. Parent → Child Communication

		Problem: Pass data from parent to child.

			Parent HTML: <app-child [data]="parentData"></app-child>

			Child TS: @Input() data: string;

	3. Child → Parent Communication

		Problem: Send data from child to parent.

			@Output() notify = new EventEmitter<string>();

			sendData() {
			  this.notify.emit("Hello Parent");
			}

			Parent: <app-child (notify)="handle($event)"></app-child>

	4. Custom Pipe

		Problem: Create a pipe that truncates text.

			ng generate pipe pipe-name

			@Pipe({ name: 'truncate' })
			export class TruncatePipe {
			  transform(value: string, limit: number = 10) {
			    return value.length > limit ? value.slice(0, limit) + '...' : value;
			  }
			}

			Usage: {{ text | truncate:15 }}

		Problem: Create a Custom Pipe

			@Pipe({name: 'capitalize'})
			export class CapitalizePipe {
			  transform(value: string) {
			    return value.toUpperCase();
			  }
			}

	5. Custom Directive (Highlight on Hover)

		Problem: Highlight text on hover.

			ng generate directive directive-name

			@Directive({
			  selector: '[appHighlight]'
			})
			export class HighlightDirective {

			  constructor(private el: ElementRef) {}

			  @HostListener('mouseenter') onEnter() {
			    this.el.nativeElement.style.backgroundColor = 'yellow';
			  }

			  @HostListener('mouseleave') onLeave() {
			    this.el.nativeElement.style.backgroundColor = 'transparent';
			  }
			}

		Problem: Create a Custom Directive

			@Directive({selector: '[highlight]'})
			export class HighlightDirective {
			 constructor(el: ElementRef) {
			   el.nativeElement.style.background = 'yellow';
			 }
			}

	6. HTTP Interceptor (JWT Token)

		ng generate interceptor auth

		Problem: Attach token to every API request.

			@Injectable()
			export class AuthInterceptor implements HttpInterceptor {

			  intercept(req: HttpRequest<any>, next: HttpHandler) {
			    const token = localStorage.getItem('token');

			    const cloned = req.clone({
			      setHeaders: { Authorization: `Bearer ${token}` }
			    });	

			    return next.handle(cloned);
			  }
			}

			// How to handle 401 errors globally?

	7. Dynamic Form (Reactive Forms)

		Problem: Add/remove fields dynamically.

			form = new FormGroup({
			  items: new FormArray([])
			});

			get items() {
			  return this.form.get('items') as FormArray;
			}

			addItem() {
			  this.items.push(new FormControl(''));
			}

	8. TrackBy Optimization

		Problem: Optimize ngFor rendering.

			<div *ngFor="let item of items; trackBy: trackById">
			  {{ item.name }}
			</div>

			trackById(index: number, item: any) {
			  return item.id;
			}

			// Why is this important?

	9. Shared Service for Data Sharing

		Problem: Share data between unrelated components.

			@Injectable({ providedIn: 'root' })
			export class DataService {
			  private subject = new BehaviorSubject<any>(null);
			  data$ = this.subject.asObservable();

			  setData(value: any) {
			    this.subject.next(value);
			  }
			}

	10. Lazy Loaded Module

		Problem: Load module only when needed.

			const routes: Routes = [
			  {
			    path: 'admin',
			    loadChildren: () => import('./admin/admin.module')
			      .then(m => m.AdminModule)
			  }
			];

	11. Debounced Button Click (Prevent Double Submit)

		Problem: 

			click$ = new Subject();

			ngOnInit() {
			  this.click$.pipe(
			    debounceTime(500)
			  ).subscribe(() => this.save());
			}

			onClick() {
			  this.click$.next();
			}

	12. Build a Reusable Table Component
	
		Problem: Create reusable table with: Dynamic columns, Sorting, Pagination

		What Interviewer Expects: Input for columns, Output for events, Reusability design

	13. Error Handling in HTTP

		this.http.get('/api').pipe(
		  catchError(err => {
		    console.error(err);
		    return of([]);
		  })
		).subscribe();

	14. Observable vs Promise (Coding)

		Problem: Convert Promise to Observable.

			from(fetch('/api'))

	15. Mini Project Question (Very Common)

		Build a Todo App with:

			- Add task
			- Delete task
			- Mark complete
			- Persist in localStorage