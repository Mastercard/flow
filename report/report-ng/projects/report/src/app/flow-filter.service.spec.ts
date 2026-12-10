import { TestBed } from '@angular/core/testing';
import { ActivatedRoute, convertToParamMap, ParamMap } from '@angular/router';
import { BehaviorSubject } from 'rxjs';
import { FlowFilterService } from './flow-filter.service';
import { Entry } from './types';

describe('FlowFilterService', () => {
  let service: FlowFilterService;
  let queryParams: BehaviorSubject<ParamMap>;

  beforeEach(() => {
    queryParams = new BehaviorSubject<ParamMap>(convertToParamMap({}));
    TestBed.configureTestingModule({
      providers: [
        FlowFilterService,
        {
          provide: ActivatedRoute,
          useValue: { queryParamMap: queryParams.asObservable() },
        },
      ],
    });
    service = TestBed.inject(FlowFilterService);
  });

  it('matches descriptions case-insensitively with regular expressions', () => {
    service.setDescriptionMatch('^payment.*auth$');

    expect(service.passes(entry('Payment Pre-Auth'))).toBeTrue();
    expect(service.passes(entry('PAYMENT AUTH'))).toBeTrue();
    expect(service.passes(entry('Refund Auth'))).toBeFalse();

    service.setDescriptionMatch('REFUND');

    expect(service.passes(entry('refund flow'))).toBeTrue();
    expect(service.passes(entry('Payment Pre-Auth'))).toBeFalse();
  });

  it('falls back to case-insensitive text matching for invalid regular expressions', () => {
    service.setDescriptionMatch('flow [1');

    expect(service.passes(entry('Flow [1]'))).toBeTrue();
    expect(service.passes(entry('FLOW [12]'))).toBeTrue();
    expect(service.passes(entry('Flow [2]'))).toBeFalse();
  });

  it('hydrates description filters from query params and resets on clear', () => {
    queryParams.next(convertToParamMap({ dsc: 'CHECKOUT' }));

    expect(service.passes(entry('checkout flow'))).toBeTrue();
    expect(service.passes(entry('refund flow'))).toBeFalse();

    service.clear();

    expect(service.passes(entry('refund flow'))).toBeTrue();
  });

  it('ignores description updates while locked', () => {
    service.setDescriptionMatch('alpha');
    service.lock(true);
    service.setDescriptionMatch('beta');

    expect(service.passes(entry('Alpha'))).toBeTrue();
    expect(service.passes(entry('Beta'))).toBeFalse();
  });
});

function entry(description: string): Entry {
  return {
    description,
    tags: [],
    detail: 'detail',
  };
}
