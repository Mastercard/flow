import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideZoneChangeDetection } from '@angular/core';

import { HighlightedTextComponent } from './highlighted-text.component';
import { MsgSearchService } from '../msg-search.service';

describe('HighlightedTextComponent', () => {
  let component: HighlightedTextComponent;
  let fixture: ComponentFixture<HighlightedTextComponent>;
  let searchService: MsgSearchService;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [HighlightedTextComponent],
      providers: [provideZoneChangeDetection()],
    })
      .compileComponents();

    searchService = TestBed.inject(MsgSearchService);
    fixture = TestBed.createComponent(HighlightedTextComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('highlights matches case-insensitively while preserving original casing', () => {
    fixture.componentRef.setInput('content', 'Sorry Ava, no BRIE today, or ever.');
    searchService.search('brie');
    fixture.detectChanges();

    const compiled = fixture.nativeElement as HTMLElement;
    expect(Array.from(compiled.querySelectorAll('mark.hl_chunk')).map(e => e.textContent))
      .toEqual(['BRIE']);
    expect(compiled.querySelector('pre')!.textContent)
      .toBe('Sorry Ava, no BRIE today, or ever.\n');

    searchService.search('OR');
    fixture.detectChanges();

    expect(Array.from(compiled.querySelectorAll('mark.hl_chunk')).map(e => e.textContent))
      .toEqual(['or', 'or']);
    expect(compiled.querySelector('pre')!.textContent)
      .toBe('Sorry Ava, no BRIE today, or ever.\n');
  });

  it('treats regex metacharacters as literal text and clears highlights', () => {
    fixture.componentRef.setInput('content', 'Total: $10.00 (USD) [net]');
    searchService.search('$10.00 (usd)');
    fixture.detectChanges();

    const compiled = fixture.nativeElement as HTMLElement;
    expect(Array.from(compiled.querySelectorAll('mark.hl_chunk')).map(e => e.textContent))
      .toEqual(['$10.00 (USD)']);

    searchService.search('');
    fixture.detectChanges();

    expect(compiled.querySelectorAll('mark.hl_chunk').length).toBe(0);
    expect(compiled.querySelector('pre')!.textContent)
      .toBe('Total: $10.00 (USD) [net]\n');
  });
});
