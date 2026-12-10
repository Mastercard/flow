import { Component, Input, OnChanges, OnInit, ChangeDetectionStrategy } from '@angular/core';
import { MsgSearchService } from '../msg-search.service';

export interface HighlightChunk {
  text: string;
  match: boolean;
}

@Component({
    selector: 'app-highlighted-text',
    templateUrl: './highlighted-text.component.html',
    styleUrls: ['./highlighted-text.component.css'],
    changeDetection: ChangeDetectionStrategy.Eager,
    standalone: false
})
export class HighlightedTextComponent implements OnInit, OnChanges {
  @Input() content: string | undefined = "";
  toHighlight: string = "";
  public result: HighlightChunk[] = [];

  constructor(private searchService: MsgSearchService) {
    searchService.onClear(() => {
      this.toHighlight = '';
      this.refresh();
    });
    searchService.onSearch(term => {
      this.toHighlight = term;
      this.refresh();
    });
    this.toHighlight = searchService.getTerm();
  }

  ngOnInit(): void {
    this.refresh();
  }

  ngOnChanges(): void {
    this.refresh();
  }

  refresh() {
    this.result = [];
    const content = this.content ?? '';
    if (this.toHighlight.length === 0) {
      this.result.push({ text: content, match: false });
      return;
    }

    const escaped = this.toHighlight.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
    const pattern = new RegExp(escaped, 'gi');
    let lastIndex = 0;
    let match: RegExpExecArray | null;
    while ((match = pattern.exec(content)) !== null) {
      if (match.index > lastIndex) {
        this.result.push({ text: content.slice(lastIndex, match.index), match: false });
      }
      this.result.push({ text: match[0], match: true });
      lastIndex = match.index + match[0].length;
    }
    if (lastIndex < content.length) {
      this.result.push({ text: content.slice(lastIndex), match: false });
    }
  }
}
