<script lang="ts">
    import type { Snippet } from 'svelte';

    interface Props {
        index: number;
        children: Snippet;
    }

    let { index, children }: Props = $props();
</script>

<div class="flex flex-row space-x-3 mb-16">
    <span>{index}.</span>
    <span class="text-2xl text-nowrap">{@render children()}</span>
</div>
